
package com.bbsk.biswabharatibackend.controller;

import com.bbsk.biswabharatibackend.entity.Result;
import com.bbsk.biswabharatibackend.entity.Student;
import com.bbsk.biswabharatibackend.repository.ResultRepository;
import com.bbsk.biswabharatibackend.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Controller
public class ResultController {

    private final ResultRepository resultRepository;
    private final StudentRepository studentRepository;

    @Value("${app.upload.dir}")
    private String uploadDir;

    public ResultController(ResultRepository resultRepository,
                            StudentRepository studentRepository) {
        this.resultRepository = resultRepository;
        this.studentRepository = studentRepository;
    }

    // Open Result Upload Page
    @GetMapping("/admin/results/upload/{id}")
    public String showUploadPage(@PathVariable Long id, Model model) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found"));

        model.addAttribute("student", student);

        return "admin-upload-result";
    }

    // Upload Student Result
    @PostMapping("/admin/results/upload/{id}")
    public String uploadResult(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file,
            RedirectAttributes redirectAttributes,
            Model model) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found"));

        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute(
                    "error", "Please select a file.");
            return "redirect:/admin/results/upload/" + id;
        }

        if (file.getSize() > 10L * 1024 * 1024) {
            redirectAttributes.addFlashAttribute(
                    "error", "File size must not exceed 10 MB.");
            return "redirect:/admin/results/upload/" + id;
        }

        String originalName = StringUtils.cleanPath(
                file.getOriginalFilename());

        String extension = StringUtils.getFilenameExtension(originalName);

        if (extension == null ||
                !Set.of("pdf", "jpg", "jpeg", "png")
                        .contains(extension.toLowerCase())) {

            redirectAttributes.addFlashAttribute(
                    "error", "Only PDF, JPG, JPEG and PNG files are allowed.");
            return "redirect:/admin/results/upload/" + id;
        }

        String contentType = file.getContentType();

        Set<String> allowedTypes = Set.of(
                "application/pdf",
                "image/jpeg",
                "image/png"
        );

        if (contentType == null || !allowedTypes.contains(contentType)) {
            redirectAttributes.addFlashAttribute(
                    "error", "Invalid file type.");
            return "redirect:/admin/results/upload/" + id;
        }

        try {
            Path uploadPath = Paths.get(uploadDir)
                    .toAbsolutePath().normalize();

            Files.createDirectories(uploadPath);

            String uniqueName = UUID.randomUUID()
                    + "." + extension.toLowerCase();

            Path destination = uploadPath.resolve(uniqueName).normalize();

            if (!destination.startsWith(uploadPath)) {
                throw new IOException("Invalid file path");
            }

            file.transferTo(destination);

            Result result = new Result();
            result.setFileName(originalName);
            result.setFilePath(destination.toString());
            result.setContentType(contentType);
            result.setUploadedAt(LocalDateTime.now());
            result.setStudent(student);

            resultRepository.save(result);

            model.addAttribute("student", student);

            return "admin-upload-success";

        } catch (IOException e) {

            redirectAttributes.addFlashAttribute(
                    "error", "Unable to upload the result.");

            return "redirect:/admin/results/upload/" + id;
        }
    }
}
