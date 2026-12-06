package X;

import android.content.Context;
import android.content.res.Resources;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.Mkq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5264Mkq {
    public static final ImmutableList A00;

    static {
        ImmutableList.Builder builderA0q = 7Br.A0q();
        builderA0q.add(new 1Gv(60L, 2131886448));
        builderA0q.add(new 1Gv(3600L, 2131886447));
        A00 = 393.A00(builderA0q);
    }

    public static final String A00(Context context, int i, boolean z, boolean z2) {
        String strA0x;
        String strA0y;
        int i2;
        Object[] objArrA1Y;
        if (z) {
            long j = (int) (((long) i) / 60);
            int i3 = (int) (j / 60);
            int i4 = (int) (j % 60);
            if (i3 > 0) {
                Resources resources = context.getResources();
                if (i4 > 0) {
                    i2 = 2131886489;
                    objArrA1Y = 18n.A1Z(i3, i4);
                } else {
                    i2 = 2131886488;
                    objArrA1Y = 001.A1Y(i3);
                }
                strA0x = resources.getQuantityString(i2, i3, objArrA1Y);
                csz.A0a(strA0x);
            } else {
                strA0x = 4HW.A0x(context, Integer.valueOf(i4), 2132037622);
            }
            if (!z2) {
                return strA0x;
            }
            strA0y = 4HW.A0y(context.getResources(), strA0x, 2132037623);
        } else {
            strA0y = context.getResources().getString(2132034182);
        }
        csz.A0a(strA0y);
        return strA0y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    public static final String A01(Context context, List list) {
        int i;
        String str;
        int iRound;
        String str2;
        Iterator it = list.iterator();
        int iRound2 = 0;
        boolean z = false;
        while (true) {
            String str3 = "";
            if (it.hasNext()) {
                C6237N7q c6237N7q = (C6237N7q) it.next();
                csz.A0p(c6237N7q);
                str = c6237N7q._priceType;
                csz.A0p(str);
                switch (str.hashCode()) {
                    case -2051348563:
                        str2 = "ASK_FOR_PRICE";
                        break;
                    case -1770316208:
                        str2 = "VARIES";
                        break;
                    case -1605234389:
                        str2 = "NO_PRICE";
                        break;
                    case 2166380:
                        if (!str.equals("FREE")) {
                            return "";
                        }
                        break;
                        break;
                    case 81434961:
                        if (!str.equals("VALUE")) {
                            return "";
                        }
                        String str4 = c6237N7q._structurePrice;
                        csz.A0p(str4);
                        iRound = (int) Math.round(Double.parseDouble(str4));
                        iRound2 += iRound;
                        break;
                        break;
                    case 1782520814:
                        if (!str.equals("MINIMUM")) {
                            return "";
                        }
                        String str5 = c6237N7q._structurePrice;
                        csz.A0p(str5);
                        iRound2 += (int) Math.round(Double.parseDouble(str5));
                        z = true;
                        break;
                        break;
                    case 1999208305:
                        if (str.equals("CUSTOM")) {
                            String str6 = c6237N7q._customPrice;
                            csz.A0p(str6);
                            if (str6.length() != 0) {
                                try {
                                    str3 = Integer.parseInt(str6);
                                    iRound = str3;
                                    iRound2 += iRound;
                                } catch (NumberFormatException e) {
                                    0sY.A03("ServiceItemUtil", "Failed to parse custom price as integer", new Object[]{e});
                                    return str3;
                                }
                                break;
                            }
                        }
                        return "";
                    default:
                        return "";
                }
            } else {
                String str7 = str3;
                if (!list.isEmpty()) {
                    str7 = str3;
                    if (list.get(0) != null) {
                        Object obj = list.get(0);
                        csz.A0p(obj);
                        String str8 = ((C6237N7q) obj).priceSymbol;
                        csz.A0p(str8);
                        str7 = str8;
                    }
                }
                if (iRound2 != 0) {
                    return 4HW.A0x(context, 18n.A0X(str7, z ? 001.A0u(context.getString(2132021442)) : 001.A0q(), iRound2), 2132037620);
                }
                i = 2132021441;
            }
            return context.getString(i);
        }
        if (str.equals(str2)) {
            i = 2132021443;
            return context.getString(i);
        }
        return "";
    }

    public static final String A02(Context context, List list) {
        String strA0l = ((C6237N7q) list.get(ANS.A1Y(context, list) ? 1 : 0))._serviceTitle;
        csz.A0p(strA0l);
        if (list.size() >= 2) {
            int size = list.size();
            for (int i = 1; i < size; i++) {
                String str = ((C6237N7q) list.get(i))._serviceTitle;
                csz.A0p(str);
                strA0l = Fv4.A0l(context, strA0l, str, 2132021440);
            }
        }
        return strA0l;
    }
}
