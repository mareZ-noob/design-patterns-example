public class FactoryMethodBefore {
    public static void main(String[] args) {
        DocumentCreator creator = new DocumentCreator();
        
        Document wordDoc = (WordDocument) creator.createDocument("WORD");
        wordDoc.open();
        
        Document pdfDoc = (PdfDocument) creator.createDocument("PDF");
        pdfDoc.open();
        
        Document excelDoc = (ExcelDocument) creator.createDocument("EXCEL");
        excelDoc.open();

        // Phải ép kiểu và biết chính xác kiểu trả về
    }
}

interface Document {
    void open();
}

class WordDocument implements Document {
    public void open() {
        System.out.println("Opening Word document");
    }
}

class PdfDocument implements Document {
    public void open() {
        System.out.println("Opening PDF document");
    }
}

class ExcelDocument implements Document {
    public void open() {
        System.out.println("Opening Excel document");
    }
}

class DocumentCreator {
    public Object createDocument(String type) {
        // Vi phạm Open/Closed: mỗi lần thêm loại document mới phải sửa code này
        if (type.equals("WORD")) {
            return new WordDocument();
        } else if (type.equals("PDF")) {
            return new PdfDocument();
        } else if (type.equals("EXCEL")) {
            return new ExcelDocument();
        } else {
            throw new IllegalArgumentException("Unknown document type: " + type);
        }
    }
}
