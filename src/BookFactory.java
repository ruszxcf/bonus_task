package com.library.patterns;

import com.library.model.*;

public class BookFactory {

    public static Book createBook(String type){
        if(type.equalsIgnoreCase("ebook"))
            return new EBook();
        if(type.equalsIgnoreCase("printed"))
            return new PrintedBook();
        throw new IllegalArgumentException("Unknown book type");
    }
}
