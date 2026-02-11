public class FactoryMethodAfter {
    public static void main(String[] args) {
        DocumentCreator wordCreator = new WordDocumentCreator();
        Document wordDoc = wordCreator.createDocument();
        wordDoc.open();
        
        DocumentCreator pdfCreator = new PdfDocumentCreator();
        Document pdfDoc = pdfCreator.createDocument();
        pdfDoc.open();
        
        DocumentCreator excelCreator = new ExcelDocumentCreator();
        Document excelDoc = excelCreator.createDocument();
        excelDoc.open();
        
        wordCreator.openDocument();
        pdfCreator.openDocument();

        // Mỗi creator chịu trách nhiệm tạo một loại document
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

// Abstract Creator
abstract class DocumentCreator {
    // Factory Method
    public abstract Document createDocument();
    
    public void openDocument() {
        Document doc = createDocument();
        doc.open();
    }
}

// Concrete Creators
class WordDocumentCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new WordDocument();
    }
}

class PdfDocumentCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new PdfDocument();
    }
}

class ExcelDocumentCreator extends DocumentCreator {
    @Override
    public Document createDocument() {
        return new ExcelDocument();
    }
}
