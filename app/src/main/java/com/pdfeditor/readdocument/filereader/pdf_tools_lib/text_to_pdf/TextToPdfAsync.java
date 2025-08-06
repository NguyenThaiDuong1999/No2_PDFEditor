package com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf;

import android.os.AsyncTask;
import android.util.Log;

import com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf.OnTextToPdfInterface;
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf.TextToPDFOptions;
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf.TextToPDFUtils;

public class TextToPdfAsync extends AsyncTask<Object, Object, Object> {
    private final TextToPDFUtils mTexttoPDFUtil;
    private final TextToPDFOptions mTextToPdfOptions;
    private final String mFileExtension;
    private final OnTextToPdfInterface mOnPDFCreatedInterface;
    private boolean mSuccess;
    private String mPath;

    /**
     * This is a public constructor responsible for initializing the path of the actual
     * file, the PDFUtils instance for the file, the options for text to Pdf, the file
     * extension, and the OnTextToPdfInterface instance.
     * @param textToPDFutil is the PDFUtils instance for the file.
     * @param textToPDFOptions is the options for text to Pdf.
     * @param fileExtension is the file extension name string.
     * @param onPDFCreatedInterface is the OnTextToPdfInterface instance.
     */
    public TextToPdfAsync(TextToPDFUtils textToPDFutil, TextToPDFOptions textToPDFOptions,
                          String filePath, String fileExtension, OnTextToPdfInterface onPDFCreatedInterface) {
        this.mTexttoPDFUtil = textToPDFutil;
        this.mTextToPdfOptions = textToPDFOptions;
        this.mFileExtension = fileExtension;
        this.mPath = filePath;
        this.mOnPDFCreatedInterface = onPDFCreatedInterface;
    }

    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        mSuccess = true;
        mOnPDFCreatedInterface.onPDFCreationStarted();
    }

    @Override
    protected Object doInBackground(Object[] objects) {
        try {
            mTexttoPDFUtil.createPdfFromTextFile(mPath, mTextToPdfOptions, mFileExtension);
        } catch (Exception e) {
            mSuccess = false;
            e.printStackTrace();
            Log.e("hieunt989898", "doInBackground: " + e.getMessage());
        }
        return null;
    }

    @Override
    protected void onPostExecute(Object o) {
        super.onPostExecute(o);
        mOnPDFCreatedInterface.onPDFCreated(mSuccess);
    }

}
