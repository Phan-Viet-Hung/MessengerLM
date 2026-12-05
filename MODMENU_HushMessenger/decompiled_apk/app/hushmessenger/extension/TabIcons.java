package app.hushmessenger.extension;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class TabIcons {
    static final int FALLBACK_SIDE_DP = 24;
    static final String KEY = "tab_icons";
    static final int MAX_SIDE = 128;
    static final String PICTURE = "hushmessenger-tab-";
    private static final Map<String, Bitmap> PICTURES;
    private static final Map<String, String> READ_AT;
    private static final int SOLID = 200;
    static final String[] SHOWN = {"inbox", "montage", "people", "calls", "metaai", "jewel", "more", "mesetting"};
    private static final Pattern NAME = Pattern.compile("[a-z][a-z0-9]{1,39}");
    private static final Map<String, String> PLAIN = new LinkedHashMap();

    static {
        PLAIN.put("inbox", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgBAMAAAAQtmoLAAAAHlBMVEUAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAC3KG9qAAAACnRSTlMAG6Xm/+zlDMR/UZ8JmgAAAMhJREFUeAHt07ENg1AMRdFHhdLRMAFMwAjIQnLJDgzBAAzgIgOnpPj5lm5HlH/7o1dY1nNqdZNVWwaVjZa0q2zOwKqyIwObyiztd4C+9izQwP0ZANhOwUrBRoH9DWiggf6ysgycxkB/QXAaBNWBrQKqrRTsECxDHbhqVUBA4IIgIHBBEBC4IAgIPD9gCQICFwQBgQuCgMAFQTBwd1AwUzBS0E0EJL0peN2ATYhOiE6ITohOiE6ITohOiE6ITohOiE6ITohO6DG1PpbhgjVDME0HAAAAAElFTkSuQmCC");
        PLAIN.put("montage", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAAB20lEQVR42u3aPU7DQBAF4NcE4nAD6CgQ5AgIWo6AhARpEaLnGJaSjp+QGo6QA4DoiHCuADQ0hibI0tIQlCxrOYrXO2PpzZTrbPaLPOuNPACDwWAwGMtEGzHGSGEqzhRjxGj7XXwDPWSVL302M/TQ8Lf8YdDFT3Poi9AVWb6BQdfPvZ+JATIftRCLLd/AIC4PSEQBSXlAKgpIywPsKasO799HAAEEEEBAqQ8QQAABBBBAAAEEEEAAAQQQQIACwCGadQYcIMOgvoBNfMDA4FwvIEKUO7aG0e/nv7GvFdDHTe7Y3cwM79jQCDiBgcGxc+zCmuMJq9oAO/iCgcEntp3Fa8/S1wWI8PI3PrK2ymnx2nmmCdCfu+LKWbx2TrCnBdD5d82Rs3jtfHMWc3DA9O6ff7e45SxeOx8dxRwY0Mp5j/yMprN47byWBtzmLu0+p3jtPJUEdDy8yp5gVwrQdtz9y+Qr1iUALY9dFA9YCQ8YeO2JuOQ/MgIIqAqgvuGpCKC+5awIoL7prwigvu2yuGiUN74WA5S3Hi+ybalu/l5031Xbfh/6QSX/5COAAAIIIEDPed/DD5bUHRDXHSB53vdUc926A6TO+x53vfDn/Qq27VDn/do/dxgMBoMhGT+c28Nh2E5H9AAAAABJRU5ErkJggg==");
        PLAIN.put("people", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAACj0lEQVR4Ae3aAUScYRzH8elyh5bA5k1DQFu1IFCMQY2bGRxAgA0oFwAxDqkNHO5A2IYZAACciDpAk5pRQbcBUrua20X+++LGZD13793b3ft2vy8fAI/86XnueZ87SimllFJKKaWUUkoppZRSISqOWeSwjn2c1exjHTnMIg4VUB5yKMMaVEYOHppMJZDBOaxJ58ggAR8pD0VYQIrw0EBqAiVYwEqYgCPloQS7ISV4+E8qgSLshhWRwJVUBtYmGfyTGvRx2tnDIkZxt2YUi9jzcToahKqVh9VxgXnEcF0xzOMCVkcepOI4hTlUMYNGm0EV5nAK1lbPYHUswG8LsDpYW+VgDnuIwW+xBvYE1lbrMIc0mi0Nc2Bt9Q3mMIZmG4M5sLYqwxz60Wz9dW9NlQagf0FdnDZhHUOVfojpKkLpMk7X0UofZPRJUumjvJ6lKD3M0tNEpce5ep6ulFJKKaWUUt1XDONIYQlrKGAXR7ArjrCLAtawhBTGEYOq0wCSWMYGKrCAVLCBZSQxAFLjyGAb1mZfsIxpdFUP8QZfYSHxA2/xGLeyXqSwBQu5LaTQi8jXgzkcwiLmEHPoQSSbwg4s4nYwhcgURxaXsFviElnEEeo8bMICcowC8kgjiUkMYwh/e4BhTCKJNPIo4BgWkE14CGUeDgI4jXzEa4wiqB7hFT7gO6wFB2EcQh92WviDVjHd5v1pBfst7At9CE1ZmA9VfMZTdLon+ITfMB+yCEUjPjbcCt7hPsLWPazgl4+NeQQdbxXWgPcYQtgbxBqsAavoeNswhzO8RNR6jp8wh210vBOYwwtEtSTM4QQdz7qcBqABdDcNQAPobhqABhBWGoAGoJRSSimllFJKKaWUUkop9QcatVJQGN5GKwAAAABJRU5ErkJggg==");
        PLAIN.put("calls", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAAA80lEQVR42u3cMQ6CQBCF4VfITWjknFYWa+AwFtzBDq7gAbbETdaKxFYzM3H1f9PD+5KlY1YihLyXQUmrsqrx3HXTSb1v+U6Tinn119l01sGv/uxafp+rF2EMqV9VdfE5+yUM8NDRHpDC6ldVJXvAEgpY7AE5FJDtATV4AAAAAADAdwNaez4AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAACAz17An7sAAAAA8F+A5hfhml9FbH4ZNHIdt2iQQ+IWoke5JGolfVYneRG8LwUomvzq79+Cz7UMWauSz9kn5JfzBBu5Pau/JVJ2AAAAAElFTkSuQmCC");
        PLAIN.put("metaai", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAACT0lEQVR4AezaIYzCQBSE4QsKFAYsrj5I8AIk3ifgw9l6g6w3WLzA4j36MEgEgoS8+8ViSHrs0b7SbGaSzwvCdjudL0VRFEVRojINPhRlF3wgSoZ7kKHhKAUsKNBglCGusOCKIZSGksOe5FAaSA9n2JMzenCOsoSVWMIxSgdHWIkjOnCKsoC9sIDilAPshQOUmo+dBQ6wSAcsqh1H6lq6WOEIe9MRK3TVtcRngBxnWE3OyDFQ11KeDAWuMCdXFMgQoq5lgh3usIbcscNEXYt+gPiuJf0jSF2L/0NYXYuuof5di17E/LuW5KoIdS0q46awSFMdkT61g0Xa6ZLgUztYpDsyfZL0qR1iFfoo71M7xKqpntAsJYe9Kdcwy+c8jVL93NU0cQmraKlxrsOdOvgJrKV372mQ7MTjO9AU5AO1wwX94KIpSPPN4gaPbFJuINvYrd8wwiMj3FLr4Ns88djiOdv0pyDt+b46xnPG6U9B2rEw2KMs+zqWCNpO/m2Gssxg8eIf2Mk/WCPsMcerzCP/CQk8sP1nGzdsMcZ/M8YWt/RmI/7DpQs2GKFqRtjgksBwyn26d8IafdSdPtY4pTQd1A+gI0hHkB7CuobqGqoXsd/27tgAACCIgGD/XetBQDLbwkfvgBRBiiDGtZCj4SDjJAlHebYUMGaxJrImMueyp7OnC2jsEVES0hPSE1MV1BbUVlWgrENZh7oahU0Km1SWGUhQ2qe2UnGrB1BdvER59xf19fARM2ECYhytCg4ypgzhKG/OFoxZJs1h1N/UIgAAAZjDsF+ETLy/AAAAAElFTkSuQmCC");
        PLAIN.put("muse", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAACT0lEQVR4AezaIYzCQBSE4QsKFAYsrj5I8AIk3ifgw9l6g6w3WLzA4j36MEgEgoS8+8ViSHrs0b7SbGaSzwvCdjudL0VRFEVRojINPhRlF3wgSoZ7kKHhKAUsKNBglCGusOCKIZSGksOe5FAaSA9n2JMzenCOsoSVWMIxSgdHWIkjOnCKsoC9sIDilAPshQOUmo+dBQ6wSAcsqh1H6lq6WOEIe9MRK3TVtcRngBxnWE3OyDFQ11KeDAWuMCdXFMgQoq5lgh3usIbcscNEXYt+gPiuJf0jSF2L/0NYXYuuof5di17E/LuW5KoIdS0q46awSFMdkT61g0Xa6ZLgUztYpDsyfZL0qR1iFfoo71M7xKqpntAsJYe9Kdcwy+c8jVL93NU0cQmraKlxrsOdOvgJrKV372mQ7MTjO9AU5AO1wwX94KIpSPPN4gaPbFJuINvYrd8wwiMj3FLr4Ns88djiOdv0pyDt+b46xnPG6U9B2rEw2KMs+zqWCNpO/m2Gssxg8eIf2Mk/WCPsMcerzCP/CQk8sP1nGzdsMcZ/M8YWt/RmI/7DpQs2GKFqRtjgksBwyn26d8IafdSdPtY4pTQd1A+gI0hHkB7CuobqGqoXsd/27tgAACCIgGD/XetBQDLbwkfvgBRBiiDGtZCj4SDjJAlHebYUMGaxJrImMueyp7OnC2jsEVES0hPSE1MV1BbUVlWgrENZh7oahU0Km1SWGUhQ2qe2UnGrB1BdvER59xf19fARM2ECYhytCg4ypgzhKG/OFoxZJs1h1N/UIgAAAZjDsF+ETLy/AAAAAElFTkSuQmCC");
        PLAIN.put("jewel", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgBAMAAAAQtmoLAAAAJFBMVEUAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAACmWAJHAAAADHRSTlMAKo7V8v8Fkvy6kdQEEDG6AAAAgUlEQVR4AWKgNhgFo0DIJBQPcFZEV5/eGooXRJShqmebGkoARCagaOAKJQgWoGiQIKyhEUWDKmENQSgathLWEI2iwZWwhhAUDSARtIDGLw9or46JAAAAEAT2b20GVu/dGYVfAADoB6oX7RLImskiy6pMMu66N53W6W8ZAwA6rdNmA2HvysyzpjhHAAAAAElFTkSuQmCC");
        PLAIN.put("more", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgAQMAAADYVuV7AAAABlBMVEUAAAAAAAClZ7nPAAAAAXRSTlMAQObYZgAAABxJREFUeAFjIBOMAv7/UPCBlhzywWgYjIbBKAAANijXKaI5RRgAAAAASUVORK5CYII=");
        PLAIN.put("mesetting", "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");
        PLAIN.put("search", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAACuklEQVR4AezcAUTdQRgA8B+hYQMAMNjbNvDQkMAjmBqAgIgoBADYVgC0IMoGEIACAC0oIigAoEUI6gGiVfoPAmbuevXevf/r+/EBxXf3cfd/d3cn9EgIIYQQQgghhBBCaGAea9jGCc5Q3ccZTrCNNcyjITxKEys4RdVhnGIFTdnCJPZRPXHsY9J/hREcoOpyHGAEgDCMVdyi6lHcYhXDxOR6hKpQHKHhmRpDG1XhaGPMM/MJl6j6JC7xyTMx1mHnt7GBGbTwBi/v4w1amMEG2h0WYcyAa3TQOZtoYUi+IbSw2UGRGwbU8AMn3F2MerxR7D5wYh42gFYzO+AGC57eAm4yc1g1YEZwmzkEjOue8cwh8BYjBshBZue/033vMotwYEBMZA4743pnPHM4mlB3mQtrC3pvIXMBr9aaWV87hWR+HTXV2EqicXcYVc4o7hI5rqit9GbKlvK20ps69dRAlYiW8loZeTbU0FyiURcYUt4QLhK5zqmh9USjNvSPjUSu62poJ9Goaf1jOpHrjho6rsH4nzsPHKuh80Sj3uofbxO5nquhq0SjXukfrxK5XikqCvBHUTEEtWMSjkk4PkPLiR9iPxUVSxGziorFuPeKieXok9iQiQ2Z2JIsIzbldxUVx1I+KyYOZu0pKo4mflRMHM5dVkwcTz/EC8XEBY3XiogrShWuMQVxSa9/YknXxTXV68TfLOqKuKh9iNeYQtW7IsRTBTdYxguAzP/75tHisY49fPSvqrtFiOdqdhPP1VTy46ss8WDTCb6jKW2p8yLEk2Xn+I1f+IFZfPBwi6jywxd/26MDEwBhGACCWdq2qu7uDBEhEu5G+Cfv/xO4kxOO6MgEruSEPTChozM5YQUmdHQkJ8zAhI725IQRHZnASk7Y4nOs+gHM+vjM+viM+viM+vhsb+IDAAAAAPAAAZhSG5SrhtMAAAAASUVORK5CYII=");
        PLAIN.put("games", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAADbElEQVR42u2bO0grQRSGPwvjo4pEVBAklcUlpBBrU4mFAS3FJmUahRQKaY19EG0DF6yVtGJrrYiKlRILtVDwgbcQRHOLEG6Ync3u7CN6cvef+j9zzs4/s2dmzkCECBEiRIgQHBLMsco2B1xS4546de6pcckB26wyR+JnOt5PljKn1F20U8pk6f85zmeo8OrK9db2SoXMd7seI8+Vseut7Yo8se8STYE7X8432x2FzgtqnutAnG+2a+Y75/wE1UCdb7YqE51wf4HnUNyvU+eZhXCd72XL0YlH9imxxBRJxgAYI8kUS5TY59GRv0VvWO4PcdS262PWSTtaSbPOcVs7RwyF4f44F7ZdvlEmZWQtRZk3W3sXjAft/iQ3Np29sOkxPUiwyYuN1Rsmg/36du7vMuLL8gi7tiEENgpDnGu7qAWUCmSoae2fBzMXYjZTt0o8sBGO2/xZjoJIM3QL5xfFwBeJIl/aRdUnFjVmP8iFskzn+NB8qkU/Jid40rgf3t9yQRPCk58Eo6r5IjnCRE4z4lWvxuY1miwSNoqaXj1lqgOahLlKJ1DVJNsD5mYKmnU/3pEA4pr/QsHUSB+3FvW7+239ZtB3CBnLTLilz8xEXpM0uEOdC375DsGaYORN6D2WrfoLo64DqPPH91o1aknzruhxT5+xxF9yzW0y/EqpZPFhxj25Ysn3E8YB+JVSwrJfqLhfQNXhKxt03MrzJ6WyRcYuF9OsZfBSHgPwJ6WUxVbWW+QnRt3qNohepXTiTQnqEe2azwC8S2nNcizsAsN8KrS07wC8Simt2Phk2Jk0q5AeTNbfNgF4kVIPD4qNWWfSikLZM+y03YmPuZT2FAsrzpQdhbIRYADmUtpQ2DvOlEOFshxwAGZSWla4h86UM4UyHXgAJlKaVphnzhQ1F0+GEIB7KSUtexJHqOfHiZACcCelhOXs2xHvCiUWWgBupBRTGO//QQDiJSR+EotfRsX/yMSnEuKTOfHptPgNjfgtZRds6sUfq4g/2BJ/tNgFh7vij9fFX3B0wRWT+Eu+LrhmFX/Rrf8WokoNuqDYQ3y5DYgveOqCkjPxRX8gvuwSxBe+NkZBdOlxYy6ILv4G8eX3DYh+ANGA8CcoDYh+BNSA8GdYDYh+CPcPgp8itgpK8GPQVoh9jhshQoQIEWTiL8iEt0GpVQuxAAAAAElFTkSuQmCC");
        PLAIN.put("homebase", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAAFF0lEQVR4Ae3bA5BsRxiG4ayulpexbdu2bRVi27Zt2yjFtpNVdG0bu7P3y1tVcTLn7x1t90y/VU/VFHf+wUH37DweFovFYrFYLBaLxWLzYg9ciifxBQZhDPS7MRiEL/AkLsUemBcZFNsAt6AVylIrbsEGSCjWB+dhMJQng3Ee+uD3YvPiZsyACmQGbsa8KNm64XRMgbrIFJwOnktptRqaIE80YTUUfWU4GXMgz8zBySgr5kPOY5DnHivGQ1ID3oYyNBAP4hhsg8UxAEQ8xuLYBsfgQQyEMvQ2GlAU1eDTDC8ZL8ayyLRlcXGGl7afogZB1x1vQnD1A/ZHBXJVBfbHDxBcvYnuCLbHIUeTcBwqkK8qcDwmQW6YIdCOhhx9gIVQqBbCB5AbZgmsNTAbcnATKlHoKnET5GA2mCmMKvAV5OAsdHVnQQ6+QgW873jIwXnwpfMgG7N5Xl9MgQz3wLfugQxTwIz+djFk+Abd4Vvd8Q1kuBheVoeJUIJZWBa+tixmGTNMBLP610mQ4TL43mWQgVn962sowQhUw/eqMcKY5Wt41YqQ4XSE0umQgZn96RKHq4d6hFK9fTXHzB71IZTgQYTWg8ZMzOxHvRx2uLZFrloBN6AJU3/XhBuwAnLVtvYOGrN70JZQgumoQrZV4RakoDRSuCWHf286lB6ze9CJ9pp61lXhdcjR66hCVtl7GczuQbcV4M7xZqiTbs7/nT2ze5D1ydwf2bQCUlAnpbACsml/85vmQc1QgnWQTTdAGboB2bQOlB6ze9AwKMGCyKZGKEONyKYFofSY3YOs/dV6ZNNUKENTkU315j62B7VDCSoDfgMqoQTt6PJmQgl6BnwI6gmlx+weNAZKMF/AJ+H5oPSY3YNaoATrB3wZuj6UoAVd3qtQgiMDvhE7EkqP2T3IOkTcH/BSxP3mIc6DDrB/2UzhLcaR9QtrZvegRSDDagEuR68GGRaBF1mflCsQWle4f7P9Pw+MRCVCqRIjvTr+G20IGfZBKO0DGTaEN5VhkPnj1nD6yphlEMrgVWdBhh3geztAhrPgXQMcNue/Qzl8rRzf2ZvxzOpp90KGw+Brh0EGZvS3JRyWp0ejAb7VgNH28jMzet5DkOFO+NadkIHZ/G8Rhz2CDmwKX9oUHfbaP7MF0qWQYSBq0NXVYCBkuBTBVIPhkOE+dHX3QYbhqEFQ7QY5OMCDlVwDswTas5BhKpZBoVsGUyEDM4TbfBgPGRpRi0JVi0bIMB7zIeh2hxy8gDLkuzK8ANl47kXSPZCDiz35V1rwnIuoarRADg5BvjoEctCCahRVy2MqZJiDzZDrNsMcyDAVy6Mo2wtzIcNkrIZctRomQ4a52AtF3TWQg1FYEtm2JEZBNp5bCVSOlyEHv2JBZNqC+BVy8DLKURJV42vIQSvmRWebF62Qg69RjZJqIQyHHPyAfnCtH36AHAzHQijJVsJEyMF36A+r/vgOcjARK6Gk2xAzIAeNmNc47DRCDmZgQ8RoR7RDDlqwAP7dAmiBHLRjR/yt2D5IQQ4GYkkQ8RgDIQcp7IP/KXYQUpCDkVjpdyMhBykchIRiR6ADcjDhd3LQgSPgUOwIpKAcSXX+xY8diHYoS+04ELEM2httUIbasDeyKLYTZkKdNBM7IQfFNsYkyNEkbIwcFlsFoyDDKKyCWB5aAj9DafyMJRDLY/3xMfQvH6M/ClCsJ56Hfvc8eqKAxcpxI8DjQIrFYrFYLBaLxWKx3wDsosWQdHqByAAAAABJRU5ErkJggg==");
        PLAIN.put("closefriends", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAAFFUlEQVR4Ae3bA5DlShSA4bdj1dpW4dm2bdu2bdu2zbVt27Yx5nl/Va2RnEw6uUj/VV95PLdzupO7i6FsNpvNZrPZbDabzWaz2Wy2mjgTb6IDpmIpZIP5mIZ/8ArORC6CKhdn4hX8g2mYD9lgKaaiA97EmaiJhCoNF6IDyiAelaA7LkIG/JaBi9AdJRCPytABFyINcVsKbsQsiCFL8SCy4LUsPIilEENm4UakIK46AKMgAVmAi6HtYiyABGQUDkBcdD/KICH4HfWws+rhd0gIynB/rNf6byEhm4PdsW27Yw4kZN8iLRa//P8gMbIOx2Bjx2AdJEb+C/OPUAPfQmKsAIduUACJsW9RI5w13/ta2QcP4Bi0Rg4y0BqH4UF0RjnEgzUbiAfl6IIHcRhaIwM5aI1j8AD6VOPadn8Y006ph3n+LdSHtiZ4Aqshhq3BE2gCbfXxlof9Q2mQ01GKh1GzL1qgutXDR6iCGPAx6qG6tUBfDyNqCox3o4cfNg0mOgdrfV6szzU4eHwMUbgxiKlnluqXb749sQLi0SrsDdNp/gizTE9FFyqXnXQE0b5YD1EqCHAtTlcuRxfCWB0gDorRAkF2NUTpRgRZCxRDHHSAkWopxrG3EEb/Qlx0RRi9pRi/a8F3Zyq+UAOE0d6KyehghFEDxT/mmfDdaxAHfRBmN+PpnbgDYdYH4uA1+K6jYvcXrfSnAh3hu2kQB0cgqh0BcTANvlsJcdAeUa09xMFK+K4U4iAPUS3P9WzIQG7zbhaiWpbr/shAyyAOmiCqNYE4WAbfTYc4OAhR7SCIg+nwXVeIg1sQ1W4JY1f+JsTBd4hq30EcvBnGIdhqpCNqpSvu3F0N3zVXnL+chqh1GsRBFZrDSOMhDjojanWGOBgPYz2v+Gvvhqi0m2JVeB7GaoNKiIO/EJX+gjioRBsYrQfExeFI9g6HuOgB450CcTEW6Uk++YyFuDgZgTQU4uIJJGtPQFwMRWCdDHFRgn2QbO2DksD/+xX9B3ExDXlJduw8TfmUdOC1QRHExY9Iln6EuChCG4TSYxCFB5DoPQBReBShlYrBEBcVOAWJ2imogLgYhNRY3A/NVz4guzcSrb2V77rJRzvEpCsgCovQColSKyyCKFyOmPYBRGEy6iPeq4/JEIX3EfMyMBiiMBK1EK/VwkiIwiBkIC5qhDkQhQHIQbyVgwEQhTloiLhqD6yFKPRCNuKlbPSCKKzF7ojLTkQpRKEnsuPkl98TolCKExDXXYpKiEIP5MR42ekBUajExUiIboco9UVejM53+kKUbkVC9SREaRBqhTztDIIoPY6E7AWI0gjUD2nOHwFRehYJ3esQpUloiqBqikkQpVeQFL0FUZqFtjBdW8yCKL2OpOo1iNIiw7P27lgEUXoJSdmLEKVVOBR+OxSrIrPmK3oKolSAk33ewy6AKD2KSHQvqjzsPi+F1y71sCuvwh2IVDd62DFX4i5ou8vD567ANYhkl6AMovSi4etMKS5ApDsNhRClz5GKbUvF5x6vLyeCbEdgLUTpn21OUrPxj8cJ6xDYtmgfLIUo9UftDfqb2WPY2nncrY7dQJSmoRVsDjXGOIhhI9AANkW10B9iSE/kweahLPwD8ekXZMBWjVLxBaSa3kcKfGZ7CQLE6i6WTXu8UIEbEEC2i10O2IpxDgLMdhzW7+SBqaNgC6F9sQSywWLsBVuItcMMTEcb2GJQQyAxstlsNpvNZrPZbDabzfY/eZ7SAqnSkNcAAAAASUVORK5CYII=");
        PLAIN.put("businesstools", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAAD1UlEQVR4Ae3dAWQcWRzH8YtuN9VNytmcO3sSKzj0uNA6YOu0BwDoOgjQNl1UncihFQyAVrMnBeBwAJANHG3AAUJ7LtIkRbEoaUm1lVSbtiP/fhFAvZ3Z7Ns3s/19+RAg/JeZ3Tczb75SGUkppZRSSimllFJKDeEMLuM2WthEG9uwQ9toYxMt3MZlnMEQUqQquIZlvIYd0Wss4xoq+ExqGNO4jxjmSYz7mAb/U5Uwh2ewPnuGOZTwxVXALF7AAnuBWRTwRVTDOixj1lHDwFbEIg5gGXWARRQxUE3iISwnHmISA9H5I36djLGKO7iKGqr4DkT8jSpquIo7WEV8xK+v55Hr6tiHpfQeS6hjFN02ijqW8B6W0j7qyGUziGEp7GAeZfS6MuaxA0shxgxyVT3l8N/gJk7CdydxE29Sfgh15KILKQ87LYyj342jlfJwdAGZbjLFCfctGghdA29TnJgnkcmKeABL4CmmkJWm8BSWwAMUkbkWYQk8xgSy1gQewxJYRKaqJfyFu4UxZLUxbCX8xVxDJipgPeFhZwJZbyLh4WgdBQRvFtbBO0whL03hHayDWQRtJOGScgN5q5FwKXsEwZpL9D0/v7VgHcwhSCewDXPYwzjy2jj2YA7bOIG+Nw3r4Aby3g2YG7MI0L0EC2sl5L1SggW8e+hrFcQwh3kMSvMwhxgV9K3rCdbzyxiUygmuJ1xH31qGOSxh0FqCOSyjLx3DK5jDRQxaF2EOr3AM3jsLc/iIU/DVaTSxid1Dm2jiNHx1Ch9hDmfhvUswh1X46Djudjj5x7iL4/DRKszhErx3C+aw4Gn4K7CEVjx9CAswh1tZ+Hl+JeC1Bt9r9leysOyyBnM45+GYH8NSij2cE87BHNbgvTbMoYpe1oR1qYleVoU5tOG9HZhDGb1sA9alDfSycoLlF+/twxyK6GW7sC7topcVYQ77SF0ECyTSB0AUhR++DkFR+OHrJByFH76+hkbhh68fYlH44WspIgo/fC3GReGHr+XoKPzwdUEmCj98XZKMwg9fF+Wj8MPXbSlR+OHrxqwo/PB1a2IUcvi6OZcoAtzp9nQV/gEN5ekRJaWH9FKnx1RVLx/UVtqqoPtGtFlHuL7FFv7Fj9qupr99gw3YoQ9YwKg2bPLfmGNviZf4Ez9oyzI/lbGW4sL6NCratK83fY3/YF14gr/QwK/4GVUMa9vK5P2tjVvDNoymti4O3y94pM27w1bA79jR9vVhK+EPPNcLHMJWxG9YwYFeYRK27zGDf7Cnl/iEbQg/YQZNtPA/2niZp9dYKaWUUkoppZRSSin1CXDVGLPSwNszAAAAAElFTkSuQmCC");
        PLAIN.put("privatereply", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgBAMAAAAQtmoLAAAAJ1BMVEUAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAADdEvm1AAAADXRSTlMAKo7V8v8Fkvy6kdR/OQjJgwAAALJJREFUeAFiGExgFAiZhBIAzorI6tNbQwmCiDKEerapoUSAyAS4Bq5QosACuAYJ4jQ0wjWoEqchCK5hK3EaouEaXInTEALXAOIRiilA+2VoBCAAAzEG6IgMi+leoKKD5Eh0c7FfbhISEhISEv4rJCTM24G1bsIhjByJCOtmKMLIoYuwbkojjBzrCCvfAYSH83AgXFqwAbABsAGwAbABsAGwAbABsAGwAbABsAGwASAQn+EGdstpXl9Qsz8AAAAASUVORK5CYII=");
        PLAIN.put("socialmessengercreation", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAABJklEQVR42u3ZsU3DUBhF4dMgUVjZgEkyQHagzwh0KG6ZKxgmoKBgjJQI0yFE4vjFDf9Vzn0LfKew5SeDc84555z7/2144cAbT9wm8neMP+eZLo3f/+KPjAxZCX/5YQmn+EEJU/yQhHP8gIQ5fvGEdQO/eMLD9STsuUlPeKxDXi1KeK/z5vngbkHCoQp/ZFyU8FqHvyThi00l/uUJu2r8yxL6ivz2hLL8toTS/PmE8vzzCRH86YQY/umEdVX+wJbPpoSi/A64r5/Qz1xMiifM8QG2E8/CKoPfMWR9NMiXL1++fPny5cuXL1++fPny5cuXL19+Bp90Pul80vnHAWH844Aw/nRACH8qIIZP80/qonzS+aTzSeeTziedTzqfdL5zzjnn3DXsGy14sPZOWXqBAAAAAElFTkSuQmCC");
        PICTURES = new HashMap();
        READ_AT = new HashMap();
    }

    private TabIcons() {
    }

    public static Drawable tabIcon(Drawable drawable, String str) throws PackageManager.NameNotFoundException {
        Context context;
        Drawable drawableMake;
        if (str != null) {
            try {
                if (!NAME.matcher(str).matches() || !Settings.wouldUse(KEY) || (context = Settings.appContext) == null || (drawableMake = make(context, str, drawable)) == null) {
                    return drawable;
                }
                Settings.activeAt.put(KEY, Long.valueOf(System.currentTimeMillis()));
                return drawableMake;
            } catch (OutOfMemoryError | RuntimeException e) {
                Settings.hookFailed(KEY, "Can't put your tab icon in", e);
                return drawable;
            }
        }
        return drawable;
    }

    private static Drawable make(Context context, String str, Drawable drawable) {
        Integer numColorOf;
        int iSide = side(drawable);
        Bitmap bitmapPicture = picture(file(context, str));
        if (bitmapPicture != null) {
            return draw(context, bitmapPicture, iSide, null);
        }
        String str2 = PLAIN.get(str);
        if (str2 == null || (numColorOf = colorOf(drawable, iSide)) == null) {
            return null;
        }
        return draw(context, SettingsIcons.bitmap(str2), iSide, numColorOf);
    }

    private static int side(Drawable drawable) {
        int iMax = Math.max(drawable == null ? 0 : drawable.getIntrinsicWidth(), drawable != null ? drawable.getIntrinsicHeight() : 0);
        return iMax > 0 ? iMax : Math.round(Resources.getSystem().getDisplayMetrics().density * 24.0f);
    }

    private static Drawable draw(Context context, Bitmap bitmap, int i, Integer num) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        float f = i;
        float fMin = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
        int iMax = Math.max(1, Math.round(bitmap.getWidth() * fMin));
        int iMax2 = Math.max(1, Math.round(bitmap.getHeight() * fMin));
        int i2 = (i - iMax) / 2;
        int i3 = (i - iMax2) / 2;
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, (Rect) null, new Rect(i2, i3, iMax + i2, iMax2 + i3), (Paint) null);
        bitmapCreateBitmap.setDensity(0);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
        bitmapDrawable.setTargetDensity(0);
        if (num != null) {
            bitmapDrawable.setTint(num.intValue());
        }
        return bitmapDrawable;
    }

    static Integer colorOf(Drawable drawable, int i) {
        if (drawable == null) {
            return null;
        }
        int iMax = Math.max(1, Math.min(i, 48));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax, Bitmap.Config.ARGB_8888);
        Rect rect = new Rect(drawable.getBounds());
        try {
            drawable.setBounds(0, 0, iMax, iMax);
            drawable.draw(new Canvas(bitmapCreateBitmap));
            drawable.setBounds(rect);
            int i2 = iMax * iMax;
            int[] iArr = new int[i2];
            bitmapCreateBitmap.getPixels(iArr, 0, iMax, 0, 0, iMax, iMax);
            bitmapCreateBitmap.recycle();
            HashMap map = new HashMap();
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                int i6 = iArr[i5];
                if (Color.alpha(i6) >= SOLID) {
                    int i7 = i6 | (-16777216);
                    int iIntValue = ((Integer) map.merge(Integer.valueOf(i7), 1, new ChatJump$$ExternalSyntheticLambda4())).intValue();
                    if (iIntValue > i3) {
                        i4 = i7;
                        i3 = iIntValue;
                    }
                }
            }
            if (i3 == 0) {
                return null;
            }
            return Integer.valueOf(i4);
        } catch (Throwable th) {
            drawable.setBounds(rect);
            throw th;
        }
    }

    static File file(Context context, String str) {
        return new File(context.getFilesDir(), PICTURE + str + ".png");
    }

    private static Bitmap picture(File file) {
        String strSignature = signature(file);
        synchronized (PICTURES) {
            try {
                if (strSignature == null) {
                    PICTURES.remove(file.getName());
                    READ_AT.remove(file.getName());
                    return null;
                }
                Bitmap bitmap = PICTURES.get(file.getName());
                if (bitmap != null && strSignature.equals(READ_AT.get(file.getName()))) {
                    return bitmap;
                }
                Bitmap bitmapDecode = decode(file);
                if (bitmapDecode == null) {
                    Log.w("MessengerLM", "A tab icon won't decode, so Messenger's own icon stays");
                    return null;
                }
                PICTURES.put(file.getName(), bitmapDecode);
                READ_AT.put(file.getName(), strSignature);
                return bitmapDecode;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static String signature(File file) {
        if (!file.isFile()) {
            return null;
        }
        return file.lastModified() + "\n" + file.length();
    }

    private static Bitmap decode(File file) {
        try {
            byte[] allBytes = Files.readAllBytes(file.toPath());
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(allBytes, 0, allBytes.length);
            if (bitmapDecodeByteArray == null || bitmapDecodeByteArray.getWidth() <= 0 || bitmapDecodeByteArray.getHeight() <= 0) {
                return null;
            }
            return bitmapDecodeByteArray;
        } catch (IOException | RuntimeException e) {
            return null;
        }
    }

    static void forget() {
        synchronized (PICTURES) {
            PICTURES.clear();
            READ_AT.clear();
        }
    }

    static String inUse(Context context) {
        if (!Settings.wouldUse(KEY)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : SHOWN) {
            String strSignature = signature(file(context, str));
            StringBuilder sbAppend = sb.append(str).append('=');
            if (strSignature == null) {
                strSignature = "plain";
            }
            sbAppend.append(strSignature).append('\n');
        }
        return sb.toString();
    }

    static List<String> shown() {
        return Arrays.asList(SHOWN);
    }
}
