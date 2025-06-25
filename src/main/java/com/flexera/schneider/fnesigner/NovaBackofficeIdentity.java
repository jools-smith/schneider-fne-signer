/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.flexera.schneider.fnesigner;

/**
 *
 * @author juliansmith
 */
public class NovaBackofficeIdentity
{
//    /**
//     * PublisherIdentityVersion=0
//     * IdentityName=Nova
//     * PublisherName=SCHNEIDR
//     * PublisherKey=bd30e80b
//     * PublisherKey=54159b18
//     * PublisherKey=18b2f252
//     * PublisherKey=789d9308
//     * PublisherKey=f9393c83
//     * SignatureType=RSA
//     * SignatureStrength=0
//     */
//    private final static String identity = 
//        "AAAP6wAAf5L/////AAAACwByAAAAAAAAAAAMAIACTm92YQAAAAAQAG8CU0NITkVJ"+
//        "RFIAAAAACwBuAL0w6AsAAAALAG4AVBWbGAAAAAsAbgAYsvJSAAAACwBuAHidkwgA"+
//        "AAALAG4A+Tk8gwAAAAsAbAAAAAADAAAACwBTAAAAAAAAAAPTAHMLI8wgAt0XAF7N"+
//        "5p9AFOJAARK79McE2R4BC6ysSXlBbATi3Gjnc/R+AHiN/1hchBwDPTfoWeHj6wM7"+
//        "g4hUvXdxAmQYuC9g/s0DUJr00NetjgOK9hnb8KKgAaTDCmXnGHECwT+2h8+LpQKD"+
//        "TpY6mWVdAD7Gb05sS3wEzsa5aFvdHAFxbSaTji8ZA9mJx1gJXWICrvqzLIiVnQTo"+
//        "VmpX47rQBN6nP7y2D3UDggZTUp2p3gHjWVrcRJLTAVCJ9xpojioBR5Dfi+SRywCh"+
//        "9WM8oVfxAln8QQ82pLUC/laSxz0uyATU2DTayRaeAeusqA5WrvACiyq5lOrwXgJh"+
//        "BYK89U3KAHA7oGALmOAENKkpGQxgmwA6lMFCK+fmAGrZeINXiAYElp28+3VE0AKC"+
//        "7IJJwaeWBK+plbT1bFABILTj3jhXdwGmWwuBtFoMAHMy8Lk00voAeLhOW57GUQIc"+
//        "4p/Um/bZAecUBJdSRIUEhU9BhsS3CwMeU4VGMZKnAheqKS6SmXgCB9iQDJ1IrAPw"+
//        "2gx8Ywv0BCkNQ8KVuGMETRY46JkWjgM64RppN+45A4d1/5sGvKwET/JD3NnZEQKJ"+
//        "0JzreU7rAVZ6olAAc5gDf4QkaX3BkQTZT7D0/0uNBBuTR4X5zQkCdrPdkc7OFAL4"+
//        "5oTwgIllAqSoBm7UkeIDJb69/ncxnwMBu64v+vRKBL3rcGHqiocEs8tJScc0UAIt"+
//        "a51dkyWGAWdhodFbzBcD3yaHdxEdjgGEt3S3w0NxA98r60vcH5YDiUcK6opt/gKm"+
//        "tZwamQxLAWNYhK8UIysEc4W54CKwvQLYePY14fkXABOIXYY79soCVUhoU6ukwwFW"+
//        "dmMkttg1AgWRYKGtTyoBvq/1BeiEDgPkZet+M/rEAeCcrWtC1hED2YMLCVw/hwG/"+
//        "EP67zmBfAenB2MBSOfMAUAkZ0PwJ8QACHrlhkMqwBPRd52PkmuYAfayX35xMvQS6"+
//        "2+LpDWY2Ae822ieX+GADIrX8s+iYxQDNN+/iZ/FmBHHEG0FpSQQDsGn2Lv5I0QCs"+
//        "KyN92+L5AczBy7Drur0AkPE12baHiAMlEYBk0eApAJRTGIgn4x8CaopVJJmlXQJT"+
//        "KAuHu6cVAjdevjCHLuUAYhvgL9Pk0ASZ5svHLqH1A4dCkhiLrR4A1O9+ZZgYLQN3"+
//        "7GNirnZhAWtUWtnwhxgA2Hf8kiq42QAuER6IV5zZALHK9Ws6k6YEzsO/kTwnHwAH"+
//        "niOPTkTLBKgAGuofd2QBGQ923/O4PADEUi8vAIagBN+n0/TR6TcAhalYOkVX3wMW"+
//        "QnSYAAAD0wCMC2VGHgLZsABeN019rNkQXgOUzhIQ+OeoBBFXLaW/teQClTXXB2k3"+
//        "aANoHr4LBF9+Ao8VZjl+IMUA5KRU14CBxAC6UU9QUZBjBCTJLdy4BosE5dRyvqVl"+
//        "fAELB6iQ+hnaBIJ36x3bb4oE6JhIaInhPwHLDEimnOH6AUuZiRIYzWYDyN5Yhipr"+
//        "iADIbogiR6ElAkFBuWuDFE0AgOiSGnL/+AIUpLfcD/WoAUGyab7sKb8BYr7dAFcQ"+
//        "VAHa/UzdpVesAZ2wcwV9Z+8AG6llc5mEHwGBSJXq7vp6AX28mjr0kVIDHmfB9fB/"+
//        "gANh/D75JoSAA1lrTzSypgoA8WloBvPATQIJZCrHYwsLBDZGGg/twXUEljvX0m6A"+
//        "6QD1XDddD7WwAVVRC5dwsx4E2EVpy2QUdwJlSEKqBV0UBFc+TDhTn5sEX1w97TXi"+
//        "wwJ0pe65U8A2BFF+1zVC6kID/l7zxhGQRANG6UYMohimBL28LbAagb0EiSLkpSsR"+
//        "9wIpzvzT5aWTATMDP5NuQ7ADcjZKJEEMegLCXfkMl6gpBE1aUBxrXUUBC4HRdmIu"+
//        "AwQPnI3Iu9HyABpgXaUI9LEBv5MeUbmUOwAPzvdnauNnBNkETc48AHEE9zba1xgR"+
//        "NAHFsnptTf8fAD8q8+6RUIMBBL6WRTmdXAIwghzLkeYyABgWq04oW1QDioPhPNMq"+
//        "eAGaTbysxEzrBCKY7uaC/z8Ew2HwwZF7PgS7crCA4ww+Ad5ogmhEfGYCnNcEwsbX"+
//        "YgTX+5KUfExqA+iDTpHjr9QCd9G91jO7HQJiJvDpyIvKA/MzmY8hNNMAsTWzX7ka"+
//        "+wJM8jvrEJVKBJ9X0VnIjNgBf9EVKzCEGQBpn8+cAOqPAeTdwkxarzYD/6CglTEh"+
//        "qgLTIhQgadJIAf2TMiHw/N0Ely1YEu1J/AGPrr+ayMqyAxo2aFyxJ3sDKLpwgDXH"+
//        "fgF9lK3pMzVjAX1p5waQFewABs7bAwqv0gMbXfB1qH0vAJM332sIWA8DDh52hFR7"+
//        "ZgPDBWSTA96fAHSIo/4xJ7kAO7M0Tuqn6APXZ68CTpzKAOx5qhu3aSAD16pgWvMn"+
//        "YwORiYTCix66Aimx6KKfxP4EDFTvXQdshABWXDuOB6JjA6WB5w25wPsA9MbZ/Lrg"+
//        "8gO2vPx742/aAIudSruK1ZoC/oOUGX4cCwILOX0/wlhEArMJTtmCvIIBHsFl93z7"+
//        "xgLFpCF9EfHOALkxEjBP0ysCFBgk4XWb0gA1RXMRAgFCA7OsEDKK/f0Cj4MKteaT"+
//        "DQLvndKvceJTAG3wgEJaVMkCgx4AXgAAAJsAoQsCEfrDj/df0nUOCbJmMQgHQxHC"+
//        "myELcvBPKw69/CaRJUOgCk+HAzNjYLCXV4MwJDNg5+9MamLPpG+iDYUCwFGaJlDn"+
//        "BA4OCdDedKNPdx0/IMHStmcLMmjxY/fjUHB6muQKj1vvtUtgsFylIXI5DgnxKxbv"+
//        "kXvAT0NwK9faSAtv2IOPZQ8htxUgo1GzpsMKj4tPHMAAAAABZwCiC0i08m1fs+/Z"+
//        "osPUTdehv+1w1MZsb7e0e18ZPS841p1rRFXtDdbBV1PV14ywhZLNEoa3pqc86rbl"+
//        "aezf52JbEWzjn7sTmRoXsx8MX/yYYrd0t3Pv/nRWxMlojKDRnttDCjhjQmPbZcW3"+
//        "fYi0iXU7wm8p79GSat9Mo8cY5Wp2Srs1urG0UtAEyN9vxFmPxdrh3S6E+SdL2HOx"+
//        "kAHfz5QsO5+g/d9ZF+jeJ5kNR6NXZe0A7HFZcMt71OiLXD9TP4Qm2nlBdHRVpc/o"+
//        "MSw2CQKx4fpDRAb4euItbTVulJ8h/D700X+WM9qVIXaQJLhzFOmJTSKUd47rTo7z"+
//        "5stZo4wLzH8aVVCegFmjL2TMCwreXrP3Jf71BErDWbqHKOwIkfbB3b15E9sebvu8"+
//        "7TfTJQR8+SsoUOU8/RJ3/CIith/H7Tw5yeR0q0oIO+zOlzw+Kcr3HyE2oymIN3I+"+
//        "Lv8mXJ0XRgQAAAHvAHALAAIAgACAAIAAoAAYAC0AQgBXAGAA8QFVFF8EFnxsAQFs"+
//        "fxsIEGZlMQUADQcJFF8EFnxsAQFsfxsIEGZlMQUADQcJFF8EFnxsAQFsfxsIEGZl"+
//        "MQUADQcJCFYlDAIwGwlwArIrEBgK1A4JUe5zkAQ9hSAwuioORQtQaW0Tsu3H8S5w"+
//        "wQoPkyIlR8DP7CFoWHJ2DglRqwpPctuBD6TQg/IPBQvxFEhQik/fAxDPmMqACu8D"+
//        "Kwsv4JKAsRZFDglwhWcXDxLuKXwkz8ORSLomC2+6zO5D0n2DUsYBCo+vBq28gJBr"+
//        "/bfRJejBUe0jZs9Sr7XW4AKvlodvIVCeoKTFMkXob5xzOAjgD0mGHOcSn2fRPykG"+
//        "D+XwG8jAL7J/c/uvaRmoYg4J0WB+z6kdxyMhEWwvaAvxkB5Sqejwuhoh4gqPYzYV"+
//        "AsAxxD2woeHkCFGCnkIPulUQQuACD0aumLHvU7m2xw4JMr4v7d3URyTQuBAWIAuw"+
//        "LA09kAIMVCMPKBs+KaEKr+452btAsdbxcRHXDgkwZ+V2kc5IJ28iDwYJYgvRsc6R"+
//        "OgXgUcn8BApvt4U0sGAQ0HXskg0mjwx34YbIb3KqdqbAMDhRUbGE8kLRkKDGr7H7"+
//        "L9EgL+edJ1cvh1iHKaGSiMhvWm5a/YAAAABlAFkLMFwwDQYJKoZIhvcNAQEBBQAD"+
//        "SwAwSAJBAI0k6wYSgo2vQrI1Ehhi2cQuAmo0GchLSQG8oelPFU+C03A7YSPShi7s"+
//        "mi20ZHIS5VTHJDrt6Rq+p7/94z6tsl8CAwEAAQAAAV8AbQswggFUAgEAMA0GCSqG"+
//        "SIb3DQEBAQUABIIBPjCCAToCAQACQQCNJOsGEoKNr0KyNRIYYtnELgJqNBnIS0kB"+
//        "vKHpTxVPgtNwO2Ej0oYu7JottGRyEuVUxyQ67ekavqe//eM+rbJfAgMBAAECQBPA"+
//        "Tc88ud4/31J20MBu3NByK85W2iDIQEAo+HNgqLfGfkrECTHDx1s2AH6kGxhHTt55"+
//        "S0P0d8z50H3wFX3zuQECIQDZC1eJp+vs/yxuBz3mlPDHtWfP4TyAtSoqmm+bnzb4"+
//        "3wIhAKZ6JsC9VQXpgkRq5DOLuX1Yk+YjfcYJQEJPjOZlrPaBAiEAxBxLbEYeFnY6"+
//        "XvCMLdxF8y0mL98EHAeVogkI70RdF2ECIBZdKn+R764PpHRUd7uE9bIlCBlOg0Lr"+
//        "UzqVPTRmTEoBAiBAZmsqgSddw0AB4BUSfhTsb4h1FXWlNOp5vi+vutTDFwAAAGUA"+
//        "igswXDANBgkqhkiG9w0BAQEFAANLADBIAkEAvMN5b8a3W/rEP069rP7PklNH8naE"+
//        "c1aFF1QX31QY31BfLNJgjBZOJ7amngEVbWkOGQkdBwHAfucbNML+7aIgewIDAQAB"+
//        "AAABYgCJCzCCAVcCAQAwDQYJKoZIhvcNAQEBBQAEggFBMIIBPQIBAAJBALzDeW/G"+
//        "t1v6xD9Ovaz+z5JTR/J2hHNWhRdUF99UGN9QXyzSYIwWTie2pp4BFW1pDhkJHQcB"+
//        "wH7nGzTC/u2iIHsCAwEAAQJBAKt2+LlDDc3cZSWIlh0tvUmSotkpNTk7z1uYhLLV"+
//        "xl4aJmLjNlnLW/Ji2HqMpC608Jim+sjXltAT/NG1e160v4kCIQD4p8MVE6WaMUgy"+
//        "mfsTXX6mE4PrDhBOHKL26katws9CDwIhAMJW1V1dKRdt4H9I+UEr7VnI+5axwk3n"+
//        "79xq2SWZrzbVAiEA0bZj0N3eGFqiIpM9b4q16wmgg9k7pTV/uDHEZH5d4L8CIQCl"+
//        "EL4flA5f8Rra4i+cFGSAe35+S7PfGh6YmESidDvnlQIhAKOpQZE+jF70ICIh4+LK"+
//        "vCy5iVsFCdBRa8+CNfidrudyAAAAFwBmC1KwetnlFwOtAyu2OZOLZNYAAAAXAGkL"+
//        "ulVW5WM2Y0bl8DfxnHM4OgAAABsAcQtablsbsfvAcXKqdrLZ7h4n/6vPlg==";
//
//    static boolean validate(final String id)
//    {
//        return identity.equals(id);
//    }
}
