package com.meta.metaai.coreux.richresponse.inlineentity;

import X.001;
import X.0S4;
import X.18k;
import X.18l;
import X.39B;
import X.3Bc;
import X.4HX;
import X.4NS;
import X.ANS;
import X.AbstractC1602L6v;
import X.AbstractC4347MLs;
import X.C3977M7a;
import X.C3978M7b;
import X.C3979M7c;
import X.C3980M7d;
import X.C3981M7e;
import X.C3982M7f;
import X.C3983M7g;
import X.C3984M7h;
import X.Fv3;
import X.Fv6;
import X.M7U;
import X.M7V;
import X.M7W;
import X.M7X;
import X.M7Y;
import X.M7Z;
import X.MN3;
import X.N1X;
import X.NGS;
import X.NT4;
import X.NT5;
import X.csz;
import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RichResponseInlineEntityManagerImpl implements NT4 {
    public final NT5 A00;
    public final NT5 A01;
    public final NT5 A02;
    public final NT5 A03;
    public final NT5 A04;
    public final NT5 A05;
    public final NT5 A06;
    public final NT5 A07;
    public final NT5 A08;
    public final NT5 A09;
    public final NT5 A0A;
    public final NT5 A0B;

    public /* synthetic */ RichResponseInlineEntityManagerImpl(NT5 nt5, NT5 nt6, NT5 nt7, NT5 nt8, NT5 nt9, NT5 nt10, NT5 nt11, NT5 nt12, NT5 nt13, NT5 nt14, int i) {
        nt5 = (i & 1) != 0 ? new N1X(5) : nt5;
        nt6 = (i & 4) != 0 ? new N1X(6) : nt6;
        nt7 = (i & 8) != 0 ? new N1X(7) : nt7;
        N1X n1x = new N1X(8);
        nt8 = (i & 32) != 0 ? new N1X(9) : nt8;
        nt9 = (i & 64) != 0 ? new N1X(10) : nt9;
        nt10 = (i & 128) != 0 ? new N1X(11) : nt10;
        nt11 = (i & 256) != 0 ? new N1X(12) : nt11;
        nt12 = (i & 512) != 0 ? new N1X(1) : nt12;
        nt13 = (i & 1024) != 0 ? new N1X(2) : nt13;
        nt14 = (i & 2048) != 0 ? new N1X(3) : nt14;
        N1X n1x2 = new N1X(4);
        4HX.A1O(nt5, nt6, nt7);
        csz.A0i(nt8);
        ANS.A1H(nt9, nt10, nt11);
        AbstractC1602L6v.A1R(nt12, nt13, nt14);
        this.A02 = nt5;
        this.A06 = nt6;
        this.A01 = nt7;
        this.A0A = n1x;
        this.A03 = nt8;
        this.A05 = nt9;
        this.A09 = nt10;
        this.A00 = nt11;
        this.A04 = nt12;
        this.A0B = nt13;
        this.A07 = nt14;
        this.A08 = n1x2;
    }

    public static Object A00(NGS ngs, Object obj, Object obj2, Object obj3, Object obj4) {
        ngs.L$0 = obj;
        ngs.L$1 = null;
        ngs.L$2 = obj2;
        ngs.L$3 = obj3;
        ngs.L$4 = obj4;
        return null;
    }

    public static void A01(NGS ngs, int i, int i2, int i3, int i4) {
        ngs.I$1 = i;
        ngs.I$2 = i2;
        ngs.I$3 = i3;
        ngs.I$4 = i4;
    }

    public static void A02(NGS ngs, Object obj, Object obj2, Object obj3, Object obj4) {
        ngs.L$5 = obj;
        ngs.L$6 = obj;
        ngs.L$7 = obj2;
        ngs.L$8 = obj3;
        ngs.L$9 = obj4;
        ngs.L$10 = obj;
        ngs.L$11 = obj;
        ngs.L$12 = obj;
        ngs.L$13 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:51:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x0121  */
    /* JADX WARN: Code duplicated, block: B:55:0x012e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0132  */
    /* JADX WARN: Code duplicated, block: B:61:0x0161 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x0162  */
    /* JADX WARN: Code duplicated, block: B:64:0x0166  */
    /* JADX WARN: Code duplicated, block: B:65:0x0178  */
    /* JADX WARN: Code duplicated, block: B:66:0x017a  */
    /* JADX WARN: Code duplicated, block: B:67:0x018c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0190  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:80:0x0203  */
    /* JADX WARN: Code duplicated, block: B:82:0x0207  */
    /* JADX WARN: Code duplicated, block: B:83:0x021a  */
    /* JADX WARN: Code duplicated, block: B:85:0x021e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0232  */
    /* JADX WARN: Code duplicated, block: B:88:0x0236  */
    /* JADX WARN: Code duplicated, block: B:89:0x024a  */
    /* JADX WARN: Code duplicated, block: B:91:0x024e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0279  */
    /* JADX WARN: Code duplicated, block: B:95:0x027d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0291  */
    /* JADX WARN: Code duplicated, block: B:98:0x0295  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00ed -> B:43:0x00ef). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:95:0x027d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // X.NT4
    public java.lang.Object ACB(android.content.Context r31, java.lang.CharSequence r32, java.util.List r33, X.5Bx r34, X.fum r35) {
        /*
            Method dump skipped, instruction units count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl.ACB(android.content.Context, java.lang.CharSequence, java.util.List, X.5Bx, X.fum):java.lang.Object");
    }

    @Override // X.NT4
    public CharSequence ACC(Context context, CharSequence charSequence, List list) {
        Object next;
        NT5 nt5;
        Fv6.A1X(context, charSequence, list);
        if (list.isEmpty()) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(charSequence);
        MN3[] mn3Arr = (MN3[]) spannableStringBuilderA0A.getSpans(0, spannableStringBuilderA0A.length(), MN3.class);
        csz.A0p(mn3Arr);
        ArrayList arrayListA0z = 001.A0z();
        int length = mn3Arr.length;
        int i = 0;
        while (true) {
            Object obj = null;
            if (i >= length) {
                break;
            }
            MN3 mn3 = mn3Arr[i];
            for (Object obj2 : list) {
                if (csz.areEqual(((AbstractC4347MLs) obj2).A00(), mn3.A00)) {
                    obj = obj2;
                    break;
                }
            }
            if (obj instanceof M7U) {
                arrayListA0z.add(mn3);
            }
            i++;
        }
        int size = arrayListA0z.size();
        ArrayList arrayListA02 = 39B.A02(arrayListA0z);
        int i2 = 0;
        for (Object obj3 : arrayListA0z) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            18l.A1P(((MN3) obj3).A00, Integer.valueOf(i3), arrayListA02);
            i2 = i3;
        }
        Map mapA0E = 4NS.A0E(arrayListA02);
        for (MN3 mn4 : mn3Arr) {
            int spanStart = spannableStringBuilderA0A.getSpanStart(mn4);
            int spanEnd = spannableStringBuilderA0A.getSpanEnd(mn4);
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!csz.areEqual(((AbstractC4347MLs) next).A00(), mn4.A00));
            AbstractC4347MLs abstractC4347MLs = (AbstractC4347MLs) next;
            if (abstractC4347MLs != null) {
                if (abstractC4347MLs instanceof M7V) {
                    nt5 = this.A02;
                } else if (abstractC4347MLs instanceof M7W) {
                    nt5 = this.A03;
                } else if (abstractC4347MLs instanceof C3984M7h) {
                    nt5 = this.A06;
                } else if (abstractC4347MLs instanceof M7U) {
                    Number numberA0m = 18k.A0m(((M7U) abstractC4347MLs).A01, mapA0E);
                    int iIntValue = numberA0m != null ? numberA0m.intValue() : -1;
                    NT5 nt6 = this.A01;
                    if (spanEnd > spanStart && (spanEnd - spanStart != 1 || spannableStringBuilderA0A.charAt(spanStart) != 8288)) {
                        spannableStringBuilderA0A.replace(spanStart, spanEnd, (CharSequence) "\u2060");
                        spanEnd = spanStart + 1;
                        if (mn4 != null) {
                            spannableStringBuilderA0A.setSpan(mn4, spanStart, spanEnd, 17);
                        }
                    }
                    nt6.DjS(context, spannableStringBuilderA0A, abstractC4347MLs, spanStart, spanEnd, 17, iIntValue, size);
                } else if (abstractC4347MLs instanceof M7Y) {
                    nt5 = this.A0A;
                } else if (abstractC4347MLs instanceof C3978M7b) {
                    nt5 = this.A05;
                } else if (abstractC4347MLs instanceof C3982M7f) {
                    nt5 = this.A09;
                } else if (abstractC4347MLs instanceof C3981M7e) {
                    nt5 = this.A00;
                } else if (abstractC4347MLs instanceof C3977M7a) {
                    nt5 = this.A04;
                } else if (abstractC4347MLs instanceof C3979M7c) {
                    nt5 = this.A0B;
                } else if (!(abstractC4347MLs instanceof M7X) && !(abstractC4347MLs instanceof M7Z)) {
                    if (abstractC4347MLs instanceof C3980M7d) {
                        nt5 = this.A07;
                    } else {
                        if (!(abstractC4347MLs instanceof C3983M7g)) {
                            throw 18k.A1A();
                        }
                        nt5 = this.A08;
                    }
                }
                nt5.DjS(context, spannableStringBuilderA0A, abstractC4347MLs, spanStart, spanEnd, 17, -1, -1);
            }
        }
        return spannableStringBuilderA0A;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RichResponseInlineEntityManagerImpl() {
        NT5 nt5 = null;
        this(nt5, nt5, nt5, nt5, nt5, nt5, nt5, nt5, nt5, nt5, 8191);
    }
}
