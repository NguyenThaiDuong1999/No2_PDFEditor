package com.pdfeditor.readdocument.filereader.pdf_tools_lib.excel_to_pdf;

public interface OnPDFCreatedInterface {
    void onPDFCreationStarted();
    void onPDFCreatedExcel(boolean success);
}
