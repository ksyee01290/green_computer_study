package com.example.book;

public class UploadedFile {
    private final String storedName;
    private final String originalName;
    private final String imagetitle;
    private final long size;

    public UploadedFile(String storedName, String originalName, String imagetitle, long size){
        this.storedName = storedName;
        this.originalName = originalName;
        this.imagetitle = imagetitle;
        this.size = size;
    }
    
    public String getStoredName() {return storedName;}
    public String getOriginalName() {return originalName;}
    public String getImagetitle() {return imagetitle;}
    public long getSize() {return size;}
}
