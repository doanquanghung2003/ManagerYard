package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;

public class QRUtill {
	
    /**
     * Tạo mã QR từ chuỗi văn bản và lưu thành file ảnh PNG
     *
     * @param text Chuỗi cần mã hóa
     * @param filePath Đường dẫn file ảnh cần lưu (ví dụ: "qr.png")
     * @param width Chiều rộng ảnh QR
     * @param height Chiều cao ảnh QR
     */
    public static void generateQRCodeImage(String text, String filePath, int width, int height) {
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        try {
            BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, width, height);
            Path path = new File(filePath).toPath();
            MatrixToImageWriter.writeToPath(bitMatrix, "PNG", path);
            System.out.println(" Đã tạo mã QR thành công tại: " + filePath);
        } catch (WriterException | IOException e) {
            System.err.println(" Lỗi tạo mã QR: " + e.getMessage());
        }
    }

}
