package generics.pb2.entity;

import generics.pb2.entity.Item.Item;

public class DigitalLibraryItem <T extends Item> implements Digital{
    private String link;

    @Override
    public String getDownloadLink() {
        return link;
    }
}
