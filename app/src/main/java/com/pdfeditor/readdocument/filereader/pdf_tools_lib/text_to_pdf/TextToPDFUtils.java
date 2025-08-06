package com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Environment;
import android.preference.PreferenceManager;
import android.util.Log;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfWriter;
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.ConstantFunc;
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf.DocFileReader;
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf.DocxFileReader;
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf.TextFileReader;
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf.TextToPDFOptions;

import java.io.FileOutputStream;
import java.io.IOException;

public class TextToPDFUtils {

    private final Activity mContext;
    private final SharedPreferences mSharedPreferences;
    private final com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf.TextFileReader mTextFileReader;
    private final com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf.DocFileReader mDocFileReader;
    private final com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf.DocxFileReader mDocxFileReader;

    public TextToPDFUtils(Activity context) {
        mContext = context;
        mTextFileReader = new TextFileReader(mContext);
        mDocFileReader = new DocFileReader(mContext);
        mDocxFileReader = new DocxFileReader(mContext);
        mSharedPreferences = PreferenceManager
                .getDefaultSharedPreferences(mContext);
    }

    /**
     * Create a PDF from a Text File
     *
     * @param mTextToPDFOptions TextToPDFOptions Object
     * @param fileExtension     file extension represented as string
     */
    public void createPdfFromTextFile(String mPath, TextToPDFOptions mTextToPDFOptions, String fileExtension)
            throws DocumentException, IOException {

        String masterpwd = mSharedPreferences.getString(ConstantFunc.MASTER_PWD_STRING, ConstantFunc.appName);

        Rectangle pageSize = new Rectangle(PageSize.getRectangle(mTextToPDFOptions.getPageSize()));
        pageSize.setBackgroundColor(getBaseColor(mTextToPDFOptions.getPageColor()));
        Document document = new Document(pageSize);

        String finalOutput = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).toString() + "/" +
                mTextToPDFOptions.getOutFileName() + ".pdf";
        Log.d("ksjdfhsdf", "createPdfFromTextFile: " + mPath);
        Log.d("ksjdfhsdf", "createPdfFromTextFile: " + finalOutput);
        PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(finalOutput));
        writer.setPdfVersion(PdfWriter.VERSION_1_7);
        if (mTextToPDFOptions.isPasswordProtected()) {
            writer.setEncryption(mTextToPDFOptions.getPassword().getBytes(),
                    masterpwd.getBytes(),
                    PdfWriter.ALLOW_PRINTING | PdfWriter.ALLOW_COPY,
                    PdfWriter.ENCRYPTION_AES_128);
        }

        document.open();

        Font myfont = new Font(mTextToPDFOptions.getFontFamily());
        myfont.setStyle(Font.NORMAL);
        myfont.setSize(mTextToPDFOptions.getFontSize());
        myfont.setColor(getBaseColor(mTextToPDFOptions.getFontColor()));
        addContentToDocument(mTextToPDFOptions, fileExtension, document, myfont);
        document.add(new Paragraph("\n"));
        document.close();
    }

    private void addContentToDocument(TextToPDFOptions mTextToPDFOptions, String fileExtension,
                                      Document document, Font myfont) throws DocumentException {
        if (fileExtension == null)
            throw new DocumentException();

        switch (fileExtension) {
            case ConstantFunc.docExtension:
                mDocFileReader.read(mTextToPDFOptions.getInFileUri(), document, myfont);
                break;
            case ConstantFunc.docxExtension:
                mDocxFileReader.read(mTextToPDFOptions.getInFileUri(), document, myfont);
                break;
            default:
                mTextFileReader.read(mTextToPDFOptions.getInFileUri(), document, myfont);
                break;
        }
    }

    /**
     * Read the BaseColor of passed color
     *
     * @param color value of color in int
     */
    private BaseColor getBaseColor(int color) {
        return new BaseColor(
                Color.red(color),
                Color.green(color),
                Color.blue(color)
        );
    }
}
