package com.apps.fast.launch.components;

import android.content.Context;

import com.apps.fast.launch.R;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The server sends events and reports already written in English. This recognises them and rewrites them in the app's language.
 * Anything it doesn't recognise is shown exactly as it was received.
 *
 * The lists live in res/values/server_messages.xml (English, what the server sends) and res/values-XX/server_messages.xml (same order).
 */
public class ServerMessages
{
    private static final int CACHE_SIZE = 200;
    private static final Pattern PARAMETER = Pattern.compile("(£?)%(\\d)\\$([sd])");

    private static String strLoadedLanguage = null;
    private static Pattern[] Patterns;
    private static int[][] PatternParameters;   //Which parameter each group of the pattern is. Negative if it's money.
    private static String[] Texts;
    private static final Map<String, String> Terms = new HashMap<>();
    private static final Map<String, String> Cache = new HashMap<>();

    private static void Load(Context context, String strLanguage)
    {
        strLoadedLanguage = strLanguage;
        Terms.clear();
        Cache.clear();

        String[] Originals = context.getResources().getStringArray(R.array.server_message_originals);
        Texts = context.getResources().getStringArray(R.array.server_message_texts);
        String[] TermOriginals = context.getResources().getStringArray(R.array.server_term_originals);
        String[] TermTexts = context.getResources().getStringArray(R.array.server_term_texts);

        //No (complete) translation for this language; leave everything in English.
        if(Texts.length != Originals.length || TermTexts.length != TermOriginals.length)
        {
            Patterns = new Pattern[0];
            return;
        }

        for(int i = 0; i < TermOriginals.length; i++)
        {
            Terms.put(TermOriginals[i], TermTexts[i]);
        }

        Patterns = new Pattern[Originals.length];
        PatternParameters = new int[Originals.length][];

        for(int i = 0; i < Originals.length; i++)
        {
            StringBuilder regex = new StringBuilder();
            Matcher matcher = PARAMETER.matcher(Originals[i]);
            int[] Parameters = new int[9];
            int lGroups = 0;
            int lPosition = 0;

            while(matcher.find())
            {
                boolean bMoney = !matcher.group(1).isEmpty();
                int lParameter = Integer.parseInt(matcher.group(2));
                regex.append(Pattern.quote(Originals[i].substring(lPosition, matcher.start())));
                regex.append(bMoney ? "£(\\d{1,9})" : (matcher.group(3).equals("d") ? "(-?\\d+)" : "(.+?)"));
                Parameters[lGroups++] = bMoney ? -lParameter : lParameter;
                lPosition = matcher.end();
            }

            regex.append(Pattern.quote(Originals[i].substring(lPosition)));
            Patterns[i] = Pattern.compile(regex.toString(), Pattern.DOTALL);
            PatternParameters[i] = Parameters;
        }
    }

    public static synchronized String Translate(Context context, String strMessage)
    {
        if(strMessage == null || strMessage.isEmpty())
            return strMessage;

        String strLanguage = context.getResources().getConfiguration().locale.getLanguage();

        if(!strLanguage.equals(strLoadedLanguage))
            Load(context, strLanguage);

        String strResult = Cache.get(strMessage);

        if(strResult == null)
        {
            strResult = TranslateNow(strMessage);

            if(Cache.size() >= CACHE_SIZE)
                Cache.clear();

            Cache.put(strMessage, strResult);
        }

        return strResult;
    }

    private static String TranslateNow(String strMessage)
    {
        if(Terms.containsKey(strMessage))
            return Terms.get(strMessage);

        for(int i = 0; i < Patterns.length; i++)
        {
            Matcher matcher = Patterns[i].matcher(strMessage);

            if(matcher.matches())
            {
                Object[] Values = new Object[9];

                for(int lGroup = 1; lGroup <= matcher.groupCount(); lGroup++)
                {
                    String strValue = matcher.group(lGroup);
                    int lParameter = PatternParameters[i][lGroup - 1];

                    if(lParameter < 0)
                        Values[-lParameter - 1] = TextUtilities.GetCurrencyString(Integer.parseInt(strValue));
                    else
                        Values[lParameter - 1] = TranslateNow(strValue); //It could be a structure, rubble, etc.
                }

                return String.format(Locale.ENGLISH, Texts[i], Values);
            }
        }

        return strMessage;
    }
}
