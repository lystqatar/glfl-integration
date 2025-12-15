package com.worldcheck.convert;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;

public class ConvertReport {
	  public String convertImageToBase64(InputStream inputStream) throws IOException {
	        // Convert ManagedCursorStreamProvider to InputStream
	        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
	        int nRead;
	        byte[] data = new byte[1024];
	        while ((nRead = inputStream.read(data, 0, data.length)) != -1) {
	            buffer.write(data, 0, nRead);
	        }
	        buffer.flush();
	        InputStream convertedInputStream = new ByteArrayInputStream(buffer.toByteArray());

	        // Read the image from the InputStream and convert it to base64
	        BufferedImage bufferedImage = javax.imageio.ImageIO.read(convertedInputStream);
	        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
	        javax.imageio.ImageIO.write(bufferedImage, "jpeg", byteArrayOutputStream);
	        byte[] imageData = byteArrayOutputStream.toByteArray();
	        String base64Image = Base64.getEncoder().encodeToString(imageData);
	        System.out.println("Base64 Encoded Image: " + base64Image);
	        return base64Image;
	    }
	}
