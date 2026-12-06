package X;

import android.content.Context;
import android.text.Editable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mly, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5303Mly {
    public final int A00;
    public final int A01;
    public final Context A02;
    public final InterfaceC6708NSc A03;
    public final MQ8 A04;
    public final C4819McB A05;
    public final MNK A06;
    public final Integer A07;
    public final Integer A08;
    public final 0V3 A09;
    public final 0V3 A0A;
    public final 0V3 A0B;
    public final 0V3 A0C;
    public final 0V3 A0D;
    public final 0V3 A0E;
    public final 0V3 A0F;
    public final 0V3 A0G;
    public final 0V3 A0H;
    public final 0V3 A0I;
    public final 0V3 A0J;
    public final 0V3 A0K;
    public final 0V3 A0L;
    public final 0V3 A0M;
    public final 0V3 A0N;
    public final 0V3 A0O;
    public final 0V3 A0P;
    public final 0V3 A0Q;
    public final 0V3 A0R;
    public final 0V3 A0S;
    public final 0V3 A0T;
    public final 0V3 A0U;
    public final 0V3 A0V;
    public final 0V3 A0W;
    public final 0V3 A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final boolean A0c;
    public final boolean A0d;
    public final boolean A0e;
    public final boolean A0f;
    public final MXB A0g;
    public final 0V3 A0h;
    public final boolean A0i;
    public static final ConcurrentHashMap A0k = 7Br.A1A();
    public static final C5119MhJ A0j = new C5119MhJ(null, 16.0f, 550);

    public C5303Mly(Context context, InterfaceC6708NSc interfaceC6708NSc, MQ8 mq8, C4819McB c4819McB, MNK mnk, Integer num, Integer num2, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        csz.A0n(context);
        this.A02 = context;
        this.A0e = z3;
        this.A0d = z4;
        this.A0Z = z5;
        this.A0c = z6;
        this.A0b = z7;
        this.A0a = z8;
        this.A0f = z9;
        this.A01 = i;
        this.A00 = i2;
        this.A08 = num;
        this.A07 = num2;
        this.A05 = c4819McB;
        this.A04 = mq8;
        this.A06 = mnk;
        this.A0Y = z10;
        this.A03 = interfaceC6708NSc;
        this.A0i = z11;
        Integer num3 = 0Rv.A01;
        this.A09 = C1618L7l.A02(num3, this, 97);
        this.A0C = C1618L7l.A02(num3, this, 100);
        this.A0A = C1618L7l.A02(num3, this, 98);
        this.A0B = C1618L7l.A02(num3, this, 99);
        this.A0D = C1618L7l.A02(num3, this, 101);
        this.A0S = C1618L7l.A02(num3, this, 111);
        this.A0Q = C1618L7l.A02(num3, this, 110);
        this.A0J = C1618L7l.A02(num3, this, 105);
        this.A0K = C1618L7l.A02(num3, this, 106);
        this.A0U = C1618L7l.A02(num3, this, 113);
        this.A0X = C1618L7l.A02(num3, this, 116);
        this.A0H = C1618L7l.A02(num3, this, 103);
        this.A0W = C1618L7l.A02(num3, this, 115);
        this.A0V = C1618L7l.A02(num3, this, 114);
        this.A0I = C1618L7l.A02(num3, this, 104);
        this.A0M = C1618L7l.A02(num3, this, 108);
        this.A0h = 0Uz.A00(num3, L7X.A00(this, i4, 35));
        this.A0E = 0Uz.A00(num3, new L7X(this));
        this.A0P = C1618L7l.A02(num3, this, 109);
        this.A0N = 0Uz.A00(num3, new NML(this, i3, 3));
        this.A0O = 0Uz.A00(num3, new NML(this, i3, 4));
        this.A0L = C1618L7l.A02(num3, this, 107);
        this.A0T = C1618L7l.A02(num3, this, 112);
        this.A0F = 0Uz.A00(num3, new NLC(this, z, z2));
        this.A0R = 0Uz.A00(num3, new C6565NMn(this));
        this.A0G = C1618L7l.A02(num3, this, 102);
        this.A0g = new MXB();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
    
        if (r6 == false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String A00(java.lang.String r13) {
        /*
            r6 = 0
            java.lang.String r7 = "http://"
            r5 = 1
            r4 = r13
            X.csz.A0q(r13, r6)
            int r9 = r7.length()
            r8 = r6
            boolean r0 = r4.regionMatches(r5, r6, r7, r8, r9)
            if (r0 != 0) goto L5b
            java.lang.String r11 = "https://"
            int r13 = r11.length()
            r8 = r4
            r9 = r5
            r10 = r6
            r12 = r6
            boolean r0 = r8.regionMatches(r9, r10, r11, r12, r13)
            if (r0 != 0) goto L5b
            r0 = 58
            int r0 = X.QJX.A0O(r4, r0, r6)
            if (r0 <= 0) goto L5c
            java.lang.String r3 = r4.substring(r6, r0)
            char r0 = r3.charAt(r6)
            boolean r0 = java.lang.Character.isLetter(r0)
            if (r0 == 0) goto L5c
            r2 = 0
        L3c:
            int r0 = r3.length()
            if (r2 >= r0) goto L7d
            char r1 = r3.charAt(r2)
            boolean r0 = java.lang.Character.isLetterOrDigit(r1)
            if (r0 != 0) goto L58
            r0 = 43
            if (r1 == r0) goto L58
            r0 = 45
            if (r1 == r0) goto L58
            r0 = 46
            if (r1 != r0) goto L5c
        L58:
            int r2 = r2 + 1
            goto L3c
        L5b:
            r6 = 1
        L5c:
            java.lang.String r11 = "www."
            r10 = 0
            int r13 = r11.length()
            r8 = r4
            r9 = r5
            r12 = r10
            boolean r0 = r8.regionMatches(r9, r10, r11, r12, r13)
            if (r0 != 0) goto L7a
            if (r6 != 0) goto L7d
            r0 = 294(0x126, float:4.12E-43)
            java.lang.String r7 = X.ANQ.A00(r0)
        L75:
            java.lang.String r0 = X.0SF.A0b(r7, r4)
            return r0
        L7a:
            if (r6 != 0) goto L7d
            goto L75
        L7d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C5303Mly.A00(java.lang.String):java.lang.String");
    }

    public static final Pattern A01(C5303Mly c5303Mly, String str, int i) {
        Pattern patternCompile;
        if (!c5303Mly.A0i) {
            Pattern patternCompile2 = Pattern.compile(str, i);
            csz.A0p(patternCompile2);
            return patternCompile2;
        }
        ConcurrentHashMap concurrentHashMap = A0k;
        MNL mnl = new MNL();
        mnl.A01 = str;
        mnl.A00 = i;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Object objPutIfAbsent = concurrentHashMap.get(mnl);
        if (objPutIfAbsent == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(mnl, (patternCompile = Pattern.compile(str, i)))) == null) {
            objPutIfAbsent = patternCompile;
        }
        csz.A0p(objPutIfAbsent);
        return (Pattern) objPutIfAbsent;
    }

    public static final void A02(Editable editable, C5303Mly c5303Mly) {
        int i;
        List listAsList;
        Object next;
        char c;
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        List listAsList2 = Arrays.asList('*', '_', '~', '+', '=', '^', '#', '\\', '`', '[', ']', '(', ')', '-', '$');
        int length = editable.length() - 1;
        char cCharValue = 57344;
        while (length > 0) {
            int i2 = length - 1;
            if (editable.charAt(i2) == '\\' && listAsList2.contains(Character.valueOf(editable.charAt(length)))) {
                char cCharAt = editable.charAt(length);
                Iterator itA15 = 001.A15(linkedHashMapA13);
                do {
                    if (!itA15.hasNext()) {
                        next = null;
                        break;
                    }
                    next = itA15.next();
                } while (((Character) ((java.util.Map.Entry) next).getValue()).charValue() != cCharAt);
                java.util.Map.Entry entry = (java.util.Map.Entry) next;
                if (entry != null) {
                    c = cCharValue;
                    cCharValue = ((Character) entry.getKey()).charValue();
                } else {
                    c = (char) (cCharValue + 1);
                    linkedHashMapA13.put(Character.valueOf(cCharValue), Character.valueOf(cCharAt));
                }
                editable.replace(i2, length + 1, String.valueOf(cCharValue));
                length -= 2;
                cCharValue = c;
            } else {
                length--;
            }
        }
        List<N13> list = (List) c5303Mly.A0G.getValue();
        MXB mxb = c5303Mly.A0g;
        ArrayList<C4419MOu> arrayListA0m = Dhh.A0m(list, 2);
        for (N13 n13 : list) {
            Matcher matcher = n13.A02.matcher(editable);
            csz.A0a(matcher);
            while (matcher.find()) {
                int iStart = matcher.start();
                int iEnd = matcher.end();
                if (n13.A04) {
                    boolean z = n13.A06;
                    4Lz r14 = new 4Lz(matcher.start(1), matcher.end(1));
                    listAsList = z ? Arrays.asList(r14, new 4Lz(matcher.start(matcher.groupCount()), matcher.end(matcher.groupCount()))) : Collections.singletonList(r14);
                } else {
                    listAsList = QJa.A00;
                }
                csz.A0g(listAsList);
                C4419MOu c4419MOu = new C4419MOu();
                c4419MOu.A01 = iStart;
                c4419MOu.A00 = iEnd;
                c4419MOu.A02 = n13;
                c4419MOu.A03 = listAsList;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0m.add(c4419MOu);
            }
        }
        Collections.sort(arrayListA0m, mxb.A00);
        int length2 = editable.length();
        LinkedList linkedList = new LinkedList();
        ArrayList arrayListA0z = 001.A0z();
        int i3 = 0;
        for (C4419MOu c4419MOu2 : arrayListA0m) {
            while (true) {
                i = c4419MOu2.A01;
                if (i > length2) {
                    if (linkedList.isEmpty()) {
                        throw 001.A0Q(18j.A00(1406));
                    }
                    Object objRemoveFirst = linkedList.removeFirst();
                    csz.A0a(objRemoveFirst);
                    length2 = 001.A00(objRemoveFirst);
                }
            }
            N13 n14 = c4419MOu2.A02;
            if ((i3 <= i && c4419MOu2.A00 <= length2) || n14.A03 || n14.A05) {
                int i4 = c4419MOu2.A00;
                List listAeJ = n14.AeJ(new C5038Mfp(editable, null, i, i4, false));
                if (n14.A01 == 0Rv.A04) {
                    Object objA0y = QJb.A0y(listAeJ);
                    if (objA0y != null) {
                        editable.setSpan(objA0y, i, i4, 33);
                    }
                } else {
                    Iterator it = listAeJ.iterator();
                    while (it.hasNext()) {
                        editable.setSpan(it.next(), i, i4, 33);
                    }
                }
                arrayListA0z.addAll(n14.A00.BVJ(editable, c4419MOu2));
                if (n14.A05) {
                    linkedList.addFirst(Integer.valueOf(length2));
                    i3 = i + 1;
                    length2 = i4 - (c4419MOu2.A03.size() < 2 ? 0 : 1);
                } else {
                    i3 = i4;
                }
            }
        }
        ArrayList arrayListA0z2 = 001.A0z();
        for (4Lz r7 : QJb.A1N(arrayListA0z)) {
            4Lz r5 = (4Lz) QJb.A10(arrayListA0z2);
            if (r5 != null) {
                int i5 = r7.A01;
                int i6 = r5.A00;
                if (i5 < i6) {
                    arrayListA0z2.set(arrayListA0z2.size() - 1, new 4Lz(r5.A01, Math.max(i6, r7.A00)));
                }
            }
            arrayListA0z2.add(r7);
        }
        for (4Lz r6 : new SRY(arrayListA0z2)) {
            int i7 = r6.A00;
            if (i7 <= editable.length()) {
                editable.delete(r6.A01, i7);
            }
        }
        if (!linkedHashMapA13.isEmpty()) {
            int length3 = editable.length();
            while (true) {
                length3--;
                if (-1 >= length3) {
                    break;
                }
                Character ch = (Character) linkedHashMapA13.get(Character.valueOf(editable.charAt(length3)));
                if (ch != null) {
                    editable.replace(length3, length3 + 1, String.valueOf(ch.charValue()));
                }
            }
        }
        int length4 = editable.length();
        int i8 = 0;
        while (i8 < length4 && Character.isWhitespace(editable.charAt(i8))) {
            i8++;
        }
        int i9 = length4;
        while (i9 > i8 && Character.isWhitespace(editable.charAt(i9 - 1))) {
            i9--;
        }
        if (i9 < length4) {
            editable.delete(i9, length4);
        }
        if (i8 > 0) {
            editable.delete(0, i8);
        }
    }
}
