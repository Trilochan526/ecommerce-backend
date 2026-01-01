package com.jay.project.sb_ecommerce.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService {
    @Override
    public String uploadImage(String path, MultipartFile file) throws IOException {
        // Get the File name of Original file
        String originalFilename = file.getOriginalFilename();

        // Generate a unique File Name
        String randomId = UUID.randomUUID().toString();
        // mat.jpg --> 1234 --> 1234.jpg
        assert originalFilename != null;
        String fileName = randomId.concat(originalFilename.substring(originalFilename.lastIndexOf(".")));
        //String filePath = path + File.pathSeparator + fileName;
        String filePath = path + File.separator + fileName;
        // Check if Path Exist and Create

        File folder  = new File(path);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        // Upload to server
        // Files.copy(file.getInputStream(), Paths.get(filePath));
        Files.copy(file.getInputStream(), Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);

        // Returning File Name
        return fileName;


    }
}
