package fi.haagahelia.filedemo.web;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class FileController {

    @Value("${upload.path}")
    private String uploadFolder;
    
    @GetMapping("/")
    public String index() {
        return "upload";
    }

    @PostMapping("/upload")
    public String fileUpload(@RequestParam("file") MultipartFile file, Model model) {
        if (file.isEmpty()) {
        	model.addAttribute("msg", "Please select a file to upload");
            return "uploadstatus";
        }

        String original = file.getOriginalFilename();
        if (original == null || original.isBlank()) {
            model.addAttribute("msg", "Please select a file to upload");
            return "uploadstatus";
        }

        try {
            String filename = Path.of(original).getFileName().toString();
            Path dir = Path.of(uploadFolder);
            Files.createDirectories(dir);
            Files.write(dir.resolve(filename), file.getBytes());
            model.addAttribute("msg", "File " + filename + " uploaded");
        } catch (IOException e) {
            model.addAttribute("msg", "Upload failed: " + e.getMessage());
        }

        return "uploadstatus";
    }
}