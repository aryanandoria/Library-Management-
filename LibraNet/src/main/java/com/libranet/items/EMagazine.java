package com.libranet.items;

public class EMagazine extends LibraryItem {
    private int issueNumber;

    public EMagazine(int id, String title, String author, int issueNumber) {
        super(id, title, author);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() { return issueNumber; }

    public void archiveIssue() {
        System.out.println("Archiving issue " + issueNumber + " of " + title);
    }

    @Override
    public String getItemType() {
        return "EMagazine";
    }
}