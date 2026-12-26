package com.collage.leon.report;

import com.lowagie.text.Image;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfPageEventHelper;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.core.io.ClassPathResource;

public class LetterHeadPageEvent extends PdfPageEventHelper {

    private Image background;

    public LetterHeadPageEvent() {
        try {
            ClassPathResource resource =
                    new ClassPathResource("image/LeonReportTemplate.png");
            background = Image.getInstance(resource.getURL());
        } catch (Exception e) {
            throw new RuntimeException("Unable to load letterhead image", e);
        }
    }

    @Override
    public void onEndPage(PdfWriter writer, com.lowagie.text.Document document) {
        try {
            PdfContentByte canvas = writer.getDirectContentUnder();
            Rectangle pageSize = document.getPageSize();

            background.scaleAbsolute(pageSize.getWidth(), pageSize.getHeight());
            background.setAbsolutePosition(0, 0);

            canvas.addImage(background);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
