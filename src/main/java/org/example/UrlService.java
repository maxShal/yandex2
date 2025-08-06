package org.example;

import java.util.HashMap;
import java.util.Map;

public class UrlService
{
    private HashMap<String,String> urls = new HashMap<>();

    private int current = 1;

    String ALPHABET = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    String coding(long num)
    {
        StringBuilder sb = new StringBuilder();
        while (num > 0)
        {
            int remind = (int) (num%62);
            sb.append(ALPHABET.charAt(remind));
            num /=62;
        }
        return sb.reverse().toString();
    }

    public String shorted(String longUrl)
    {
        if(longUrl == null)
        {
            throw new IllegalArgumentException("Ссылка пуста");
        }
        for(Map.Entry<String, String> entry: urls.entrySet())
        {
            if(entry.getValue().equals(longUrl))
            {
                return entry.getKey();
            }
        }

        String shortUrl = coding(current++);
        urls.put(shortUrl, longUrl);
        return shortUrl;
    }

    public String expend(String shortUrl)
    {
        if(shortUrl == null)
        {
            throw new IllegalArgumentException("Ссылка пуста");
        }

        if(!urls.containsKey(shortUrl))
        {
            throw new IllegalArgumentException("Нет соответствия к сокращению данной ссылки");
        }
        return urls.get(shortUrl);
    }
}
