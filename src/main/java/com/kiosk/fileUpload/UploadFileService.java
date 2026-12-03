package com.kiosk.fileUpload;

import java.io.File;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadFileService {

    public String upload(MultipartFile file) {

        boolean result = false;

        // 파일이 없는 경우
        if (file == null || file.isEmpty()) {
            return null;
        }

        // 원본 파일명
        String fileOriName = file.getOriginalFilename();

        // 확장자 추출 (.jpg, .png ...)
        String fileExtension =
                fileOriName.substring(fileOriName.lastIndexOf("."));

        // 업로드 폴더
        String uploadDir = "C:\\KIOSK\\upload";

        // 폴더가 없으면 생성
        File uploadPath = new File(uploadDir);

        if (!uploadPath.exists()) {
            uploadPath.mkdirs();
        }

        // UUID 생성
        UUID uuid = UUID.randomUUID();
        String uniqueName = uuid.toString().replace("-", "");

        // 저장될 파일 객체
        File saveFile =
                new File(uploadPath, uniqueName + fileExtension);

        try {

            file.transferTo(saveFile);
            result = true;

        } catch (Exception e) {

            e.printStackTrace();

        }

        if (result) {

            System.out.println("[UploadFileService] FILE UPLOAD SUCCESS!!");
            return uniqueName + fileExtension;

        } else {

            System.out.println("[UploadFileService] FILE UPLOAD FAIL!!");
            return null;

        }

    }

}