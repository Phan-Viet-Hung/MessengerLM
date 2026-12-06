package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ljk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2860Ljk extends 1NX {
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public 37K A03;

    /* JADX WARN: Code duplicated, block: B:100:0x0265  */
    /* JADX WARN: Code duplicated, block: B:103:0x0272 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0274  */
    /* JADX WARN: Code duplicated, block: B:108:0x0284  */
    /* JADX WARN: Code duplicated, block: B:109:0x0286  */
    /* JADX WARN: Code duplicated, block: B:113:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[LOOP:1: B:41:0x010b->B:114:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x008a  */
    /* JADX WARN: Code duplicated, block: B:26:0x008d  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ea A[PHI: r0 r7
      0x00ea: PHI (r0v42 long) = (r0v9 long), (r0v46 long) binds: [B:92:0x0250, B:35:0x00dc] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r7v6 long) = (r7v0 long), (r7v7 long) binds: [B:92:0x0250, B:35:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:40:0x0107  */
    /* JADX WARN: Code duplicated, block: B:43:0x0111  */
    /* JADX WARN: Code duplicated, block: B:48:0x013a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0141 A[PHI: r0 r7 r11 r12 r17
      0x0141: PHI (r0v41 long) = (r0v10 long), (r0v42 long), (r0v42 long) binds: [B:95:0x0258, B:90:0x0249, B:48:0x013a] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r7v5 long) = (r7v1 long), (r7v6 long), (r7v6 long) binds: [B:95:0x0258, B:90:0x0249, B:48:0x013a] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r11v6 java.lang.String) = (r11v2 java.lang.String), (r11v8 java.lang.String), (r11v8 java.lang.String) binds: [B:95:0x0258, B:90:0x0249, B:48:0x013a] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r12v7 java.lang.String) = (r12v2 java.lang.String), (r12v9 java.lang.String), (r12v10 java.lang.String) binds: [B:95:0x0258, B:90:0x0249, B:48:0x013a] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r17v2 java.lang.String) = (r17v0 java.lang.String), (r17v3 java.lang.String), (r17v3 java.lang.String) binds: [B:95:0x0258, B:90:0x0249, B:48:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x014e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0150  */
    /* JADX WARN: Code duplicated, block: B:55:0x0159  */
    /* JADX WARN: Code duplicated, block: B:58:0x0160 A[PHI: r12
      0x0160: PHI (r12v5 java.lang.String) = (r12v3 java.lang.String), (r12v3 java.lang.String), (r12v3 java.lang.String), (r12v6 java.lang.String) binds: [B:88:0x0245, B:54:0x0157, B:56:0x015d, B:57:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x0166  */
    /* JADX WARN: Code duplicated, block: B:67:0x0188  */
    /* JADX WARN: Code duplicated, block: B:70:0x01af  */
    /* JADX WARN: Code duplicated, block: B:75:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:80:0x0223  */
    /* JADX WARN: Code duplicated, block: B:82:0x022c  */
    /* JADX WARN: Code duplicated, block: B:85:0x023e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0240  */
    /* JADX WARN: Code duplicated, block: B:87:0x0242  */
    /* JADX WARN: Code duplicated, block: B:88:0x0245 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0249  */
    /* JADX WARN: Code duplicated, block: B:91:0x024c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0254 A[PHI: r0 r7
      0x0254: PHI (r0v10 long) = (r0v9 long), (r0v42 long) binds: [B:92:0x0250, B:37:0x00ee] A[DONT_GENERATE, DONT_INLINE]
      0x0254: PHI (r7v1 long) = (r7v0 long), (r7v6 long) binds: [B:92:0x0250, B:37:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x025a  */
    /* JADX WARN: Code duplicated, block: B:97:0x025d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0260  */
    /* JADX WARN: Code duplicated, block: B:99:0x0263 A[DONT_INVERT] */
    public 1Jx render(2Gk r22) {
        ArrayList arrayListA0z;
        Long lValueOf;
        Enum cachedNullableEnum;
        Enum cachedNullableEnum2;
        boolean z;
        U9U u9u;
        boolean z2;
        TimeZone timeZone;
        long timeValue;
        long timeValue2;
        String cachedNullableString;
        String strA0U;
        String cachedNullableString2;
        Enum cachedNullableEnum3;
        String cachedNullableString3;
        View.OnClickListener onClickListener;
        1Jx c2771LiJ;
        View.OnClickListener onClickListener2;
        1Jx c2771LiJ2;
        37K r15;
        3EZ cachedNullableTree;
        String cachedNullableString4;
        String cachedNullableString5;
        37K r14;
        ImmutableList cachedTreeList;
        3EZ cachedNullableTree2;
        DPY dpyA0V;
        3EZ cachedNullableTree3;
        TreeJNI cachedNullableTree4;
        3EZ cachedNullableTree5;
        String strA0V;
        csz.A0n(r22);
        18w r19 = 18w.A00(131356);
        37K r3 = this.A03.A0f();
        if (r3 == null || (cachedNullableTree5 = r3.getCachedNullableTree(-1442296241, 37K.class, -707214448)) == null) {
            arrayListA0z = 001.A0z();
            if (r3 == null) {
                lValueOf = null;
            }
            FbUserSession fbUserSession = this.A02;
            if (lValueOf != null || lValueOf.longValue() <= 18k.A0E(19I.A00(((C4642MXq) r19.get()).A00))) {
                if (r3 != null) {
                    cachedNullableEnum = r3.getCachedNullableEnum(-1833804136, U9U.A08);
                } else {
                    cachedNullableEnum = null;
                }
                if (cachedNullableEnum != U9U.A05) {
                    if (r3 != null) {
                        cachedNullableEnum2 = r3.getCachedNullableEnum(-1833804136, U9U.A08);
                    } else {
                        cachedNullableEnum2 = null;
                    }
                    z = cachedNullableEnum2 == U9U.A04;
                }
            }
            if (r3 != null) {
                u9u = (U9U) r3.getCachedNullableEnum(-1833804136, U9U.A08);
            } else {
                u9u = null;
            }
            if (lValueOf != null || lValueOf.longValue() <= 18k.A0E(19I.A00(((C4642MXq) r19.get()).A00))) {
                z2 = false;
            } else {
                z2 = true;
            }
            csz.A0n(fbUserSession);
            C2939Ll1 c2939Ll1 = new C2939Ll1();
            c2939Ll1.A01 = fbUserSession;
            c2939Ll1.A04 = z;
            c2939Ll1.A00 = u9u;
            c2939Ll1.A02 = arrayListA0z;
            c2939Ll1.A03 = z2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            timeZone = TimeZone.getDefault();
            if (r3 != null || (cachedNullableTree4 = r3.getCachedNullableTree(-338933785, 37K.class, -1251530923)) == null) {
                timeValue = -1;
                timeValue2 = -1;
                if (r3 == null) {
                    cachedNullableString = null;
                    strA0U = null;
                    cachedNullableString2 = null;
                    if (r3 == null) {
                        cachedNullableEnum3 = null;
                    } else {
                        cachedNullableEnum3 = r3.getCachedNullableEnum(576854523, MGC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    }
                }
                if (cachedNullableEnum3 == MGC.MESSAGING_APPOINTMENTS_WEBHOOK) {
                    if (r3 != null) {
                        cachedNullableString5 = r3.getCachedNullableString(1966247764);
                        if (cachedNullableString5 != null && !QJX.A19(cachedNullableString5)) {
                            cachedNullableString = cachedNullableString5;
                        }
                        r15 = r3.A0g();
                        if (r15 != null && (cachedNullableTree = r15.getCachedNullableTree(1658771266, 37K.class, -611017413)) != null && (cachedNullableString4 = cachedNullableTree.getCachedNullableString(-2076227591)) != null) {
                            timeZone = TimeZone.getTimeZone(cachedNullableString4);
                        }
                    }
                } else if (r3 != null) {
                    r15 = r3.A0g();
                    if (r15 != null) {
                        timeZone = TimeZone.getTimeZone(cachedNullableString4);
                    }
                }
                csz.A0p(timeZone);
                if (r3 != null) {
                    cachedNullableString3 = r3.getCachedNullableString(1164250357);
                } else {
                    cachedNullableString3 = null;
                }
                C3433Lsz c3433Lsz = new C3433Lsz();
                c3433Lsz.A02 = fbUserSession;
                c3433Lsz.A01 = timeValue;
                c3433Lsz.A00 = timeValue2;
                c3433Lsz.A08 = true;
                c3433Lsz.A07 = timeZone;
                c3433Lsz.A04 = strA0U;
                c3433Lsz.A05 = cachedNullableString2;
                c3433Lsz.A06 = cachedNullableString3;
                c3433Lsz.A03 = cachedNullableString;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (r3 != null || r3.getTimeValue(-1573145462) <= 18k.A0E(19I.A00(((C4642MXq) r19.get()).A00))) {
                    onClickListener = null;
                } else {
                    onClickListener = this.A00;
                }
                c2771LiJ = new C2771LiJ();
                c2771LiJ.A02 = fbUserSession;
                c2771LiJ.A00 = onClickListener;
                c2771LiJ.A01 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (r3 != null) {
                    onClickListener2 = null;
                } else if (r3.getTimeValue(-1573145462) > 18k.A0E(19I.A00(((C4642MXq) r19.get()).A00))) {
                    onClickListener2 = this.A01;
                } else {
                    onClickListener2 = null;
                }
                c2771LiJ2 = new C2771LiJ();
                c2771LiJ2.A02 = fbUserSession;
                c2771LiJ2.A00 = null;
                c2771LiJ2.A01 = onClickListener2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                new 2Ae(r22.A0D);
                C3810Lz7 c3810Lz7 = new C3810Lz7();
                c3810Lz7.A01 = c2939Ll1.makeShallowCopy();
                c3810Lz7.A00 = c3433Lsz.makeShallowCopy();
                if (r3 != null || r3.getCachedNullableString(1164250357) == null) {
                    c2771LiJ2 = c2771LiJ;
                }
                20X r0 = 1Rt.A02;
                C2772LiK c2772LiK = new C2772LiK();
                c2772LiK.A02 = c3810Lz7;
                c2772LiK.A00 = c2771LiJ2;
                c2772LiK.A01 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2772LiK;
            }
            timeValue = cachedNullableTree4.getTimeValue(109757538);
            timeValue2 = cachedNullableTree4.getTimeValue(100571);
            r14 = r3.A0g();
            if (r14 == null) {
                cachedNullableString = null;
                strA0U = null;
                cachedNullableString2 = null;
                if (r3 == null) {
                    cachedNullableEnum3 = null;
                }
                if (cachedNullableEnum3 == MGC.MESSAGING_APPOINTMENTS_WEBHOOK) {
                    if (r3 != null) {
                        cachedNullableString5 = r3.getCachedNullableString(1966247764);
                        if (cachedNullableString5 != null) {
                            cachedNullableString = cachedNullableString5;
                        }
                        r15 = r3.A0g();
                        if (r15 != null) {
                            timeZone = TimeZone.getTimeZone(cachedNullableString4);
                        }
                    }
                } else if (r3 != null) {
                    r15 = r3.A0g();
                    if (r15 != null) {
                        timeZone = TimeZone.getTimeZone(cachedNullableString4);
                    }
                }
                csz.A0p(timeZone);
                if (r3 != null) {
                    cachedNullableString3 = r3.getCachedNullableString(1164250357);
                } else {
                    cachedNullableString3 = null;
                }
                C3433Lsz c3433Lsz2 = new C3433Lsz();
                c3433Lsz2.A02 = fbUserSession;
                c3433Lsz2.A01 = timeValue;
                c3433Lsz2.A00 = timeValue2;
                c3433Lsz2.A08 = true;
                c3433Lsz2.A07 = timeZone;
                c3433Lsz2.A04 = strA0U;
                c3433Lsz2.A05 = cachedNullableString2;
                c3433Lsz2.A06 = cachedNullableString3;
                c3433Lsz2.A03 = cachedNullableString;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (r3 != null) {
                    onClickListener = null;
                } else {
                    onClickListener = null;
                }
                c2771LiJ = new C2771LiJ();
                c2771LiJ.A02 = fbUserSession;
                c2771LiJ.A00 = onClickListener;
                c2771LiJ.A01 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (r3 != null) {
                    onClickListener2 = null;
                } else if (r3.getTimeValue(-1573145462) > 18k.A0E(19I.A00(((C4642MXq) r19.get()).A00))) {
                    onClickListener2 = this.A01;
                } else {
                    onClickListener2 = null;
                }
                c2771LiJ2 = new C2771LiJ();
                c2771LiJ2.A02 = fbUserSession;
                c2771LiJ2.A00 = null;
                c2771LiJ2.A01 = onClickListener2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                new 2Ae(r22.A0D);
                C3810Lz7 c3810Lz8 = new C3810Lz7();
                c3810Lz8.A01 = c2939Ll1.makeShallowCopy();
                c3810Lz8.A00 = c3433Lsz2.makeShallowCopy();
                if (r3 != null) {
                    c2771LiJ2 = c2771LiJ;
                } else {
                    c2771LiJ2 = c2771LiJ;
                }
                20X r1 = 1Rt.A02;
                C2772LiK c2772LiK2 = new C2772LiK();
                c2772LiK2.A02 = c3810Lz8;
                c2772LiK2.A00 = c2771LiJ2;
                c2772LiK2.A01 = r1;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2772LiK2;
            }
            strA0U = r14.A0U();
            cachedTreeList = r14.getCachedTreeList(1445858595, 37K.class, -2008848902);
            cachedNullableString2 = null;
            if (!cachedTreeList.isEmpty()) {
                dpyA0V = 18l.A0V(cachedTreeList);
                while (dpyA0V.hasNext()) {
                    cachedNullableTree3 = ((3EZ) dpyA0V.next()).getCachedNullableTree(-612351174, 37K.class, -395518755);
                    if (cachedNullableTree3 != null) {
                        cachedNullableString2 = cachedNullableTree3.getCachedNullableString(1633468774);
                        break;
                    }
                }
            }
            cachedNullableTree2 = r14.getCachedNullableTree(-1147692044, 37K.class, -1888075512);
            if (cachedNullableTree2 != null) {
                cachedNullableString = cachedNullableTree2.getCachedNullableString(434280568);
            } else {
                cachedNullableString = null;
            }
            cachedNullableEnum3 = r3.getCachedNullableEnum(576854523, MGC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
            if (cachedNullableEnum3 == MGC.MESSAGING_APPOINTMENTS_WEBHOOK) {
                if (r3 != null) {
                    cachedNullableString5 = r3.getCachedNullableString(1966247764);
                    if (cachedNullableString5 != null) {
                        cachedNullableString = cachedNullableString5;
                    }
                    r15 = r3.A0g();
                    if (r15 != null) {
                        timeZone = TimeZone.getTimeZone(cachedNullableString4);
                    }
                }
            } else if (r3 != null) {
                r15 = r3.A0g();
                if (r15 != null) {
                    timeZone = TimeZone.getTimeZone(cachedNullableString4);
                }
            }
            csz.A0p(timeZone);
            if (r3 != null) {
                cachedNullableString3 = r3.getCachedNullableString(1164250357);
            } else {
                cachedNullableString3 = null;
            }
            C3433Lsz c3433Lsz3 = new C3433Lsz();
            c3433Lsz3.A02 = fbUserSession;
            c3433Lsz3.A01 = timeValue;
            c3433Lsz3.A00 = timeValue2;
            c3433Lsz3.A08 = true;
            c3433Lsz3.A07 = timeZone;
            c3433Lsz3.A04 = strA0U;
            c3433Lsz3.A05 = cachedNullableString2;
            c3433Lsz3.A06 = cachedNullableString3;
            c3433Lsz3.A03 = cachedNullableString;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (r3 != null) {
                onClickListener = null;
            } else {
                onClickListener = null;
            }
            c2771LiJ = new C2771LiJ();
            c2771LiJ.A02 = fbUserSession;
            c2771LiJ.A00 = onClickListener;
            c2771LiJ.A01 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (r3 != null) {
                onClickListener2 = null;
            } else if (r3.getTimeValue(-1573145462) > 18k.A0E(19I.A00(((C4642MXq) r19.get()).A00))) {
                onClickListener2 = this.A01;
            } else {
                onClickListener2 = null;
            }
            c2771LiJ2 = new C2771LiJ();
            c2771LiJ2.A02 = fbUserSession;
            c2771LiJ2.A00 = null;
            c2771LiJ2.A01 = onClickListener2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            new 2Ae(r22.A0D);
            C3810Lz7 c3810Lz9 = new C3810Lz7();
            c3810Lz9.A01 = c2939Ll1.makeShallowCopy();
            c3810Lz9.A00 = c3433Lsz3.makeShallowCopy();
            if (r3 != null) {
                c2771LiJ2 = c2771LiJ;
            } else {
                c2771LiJ2 = c2771LiJ;
            }
            20X r2 = 1Rt.A02;
            C2772LiK c2772LiK3 = new C2772LiK();
            c2772LiK3.A02 = c3810Lz9;
            c2772LiK3.A00 = c2771LiJ2;
            c2772LiK3.A01 = r2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2772LiK3;
        }
        ImmutableList immutableListA0N = cachedNullableTree5.A0N(-497537902, 37K.class);
        37K r4 = r3.A0g();
        if (r4 == null || (strA0V = r4.A0V()) == null) {
            strA0V = "";
        }
        arrayListA0z = 001.A0z();
        if (!immutableListA0N.isEmpty()) {
            Iterator it = immutableListA0N.iterator();
            while (it.hasNext()) {
                InterfaceC6985NbE interfaceC6985NbEA0o = ((37K) it.next()).A0o();
                csz.A0a(interfaceC6985NbEA0o);
                arrayListA0z.add(C6237N7q.A01(interfaceC6985NbEA0o, strA0V));
            }
        }
        lValueOf = Long.valueOf(r3.getTimeValue(-1573145462));
        FbUserSession fbUserSession2 = this.A02;
        if (lValueOf != null) {
            if (r3 != null) {
                cachedNullableEnum = r3.getCachedNullableEnum(-1833804136, U9U.A08);
            } else {
                cachedNullableEnum = null;
            }
            if (cachedNullableEnum != U9U.A05) {
                if (r3 != null) {
                    cachedNullableEnum2 = r3.getCachedNullableEnum(-1833804136, U9U.A08);
                } else {
                    cachedNullableEnum2 = null;
                }
                if (cachedNullableEnum2 == U9U.A04) {
                }
            }
        } else {
            if (r3 != null) {
                cachedNullableEnum = r3.getCachedNullableEnum(-1833804136, U9U.A08);
            } else {
                cachedNullableEnum = null;
            }
            if (cachedNullableEnum != U9U.A05) {
                if (r3 != null) {
                    cachedNullableEnum2 = r3.getCachedNullableEnum(-1833804136, U9U.A08);
                } else {
                    cachedNullableEnum2 = null;
                }
                if (cachedNullableEnum2 == U9U.A04) {
                }
            }
        }
        if (r3 != null) {
            u9u = (U9U) r3.getCachedNullableEnum(-1833804136, U9U.A08);
        } else {
            u9u = null;
        }
        if (lValueOf != null) {
            z2 = false;
        } else {
            z2 = false;
        }
        csz.A0n(fbUserSession2);
        C2939Ll1 c2939Ll2 = new C2939Ll1();
        c2939Ll2.A01 = fbUserSession2;
        c2939Ll2.A04 = z;
        c2939Ll2.A00 = u9u;
        c2939Ll2.A02 = arrayListA0z;
        c2939Ll2.A03 = z2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        timeZone = TimeZone.getDefault();
        if (r3 != null) {
            timeValue = -1;
            timeValue2 = -1;
            if (r3 == null) {
                r14 = r3.A0g();
                if (r14 == null) {
                    strA0U = r14.A0U();
                    cachedTreeList = r14.getCachedTreeList(1445858595, 37K.class, -2008848902);
                    cachedNullableString2 = null;
                    if (!cachedTreeList.isEmpty()) {
                        dpyA0V = 18l.A0V(cachedTreeList);
                        while (dpyA0V.hasNext()) {
                            cachedNullableTree3 = ((3EZ) dpyA0V.next()).getCachedNullableTree(-612351174, 37K.class, -395518755);
                            if (cachedNullableTree3 != null) {
                                cachedNullableString2 = cachedNullableTree3.getCachedNullableString(1633468774);
                                break;
                            }
                        }
                    }
                    cachedNullableTree2 = r14.getCachedNullableTree(-1147692044, 37K.class, -1888075512);
                    if (cachedNullableTree2 != null) {
                        cachedNullableString = cachedNullableTree2.getCachedNullableString(434280568);
                    } else {
                        cachedNullableString = null;
                    }
                }
                cachedNullableEnum3 = r3.getCachedNullableEnum(576854523, MGC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
            }
            if (cachedNullableEnum3 == MGC.MESSAGING_APPOINTMENTS_WEBHOOK) {
                if (r3 != null) {
                    cachedNullableString5 = r3.getCachedNullableString(1966247764);
                    if (cachedNullableString5 != null) {
                        cachedNullableString = cachedNullableString5;
                    }
                    r15 = r3.A0g();
                    if (r15 != null) {
                        timeZone = TimeZone.getTimeZone(cachedNullableString4);
                    }
                }
            } else if (r3 != null) {
                r15 = r3.A0g();
                if (r15 != null) {
                    timeZone = TimeZone.getTimeZone(cachedNullableString4);
                }
            }
            csz.A0p(timeZone);
            if (r3 != null) {
                cachedNullableString3 = r3.getCachedNullableString(1164250357);
            } else {
                cachedNullableString3 = null;
            }
            C3433Lsz c3433Lsz4 = new C3433Lsz();
            c3433Lsz4.A02 = fbUserSession2;
            c3433Lsz4.A01 = timeValue;
            c3433Lsz4.A00 = timeValue2;
            c3433Lsz4.A08 = true;
            c3433Lsz4.A07 = timeZone;
            c3433Lsz4.A04 = strA0U;
            c3433Lsz4.A05 = cachedNullableString2;
            c3433Lsz4.A06 = cachedNullableString3;
            c3433Lsz4.A03 = cachedNullableString;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (r3 != null) {
                onClickListener = null;
            } else {
                onClickListener = null;
            }
            c2771LiJ = new C2771LiJ();
            c2771LiJ.A02 = fbUserSession2;
            c2771LiJ.A00 = onClickListener;
            c2771LiJ.A01 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (r3 != null) {
                onClickListener2 = null;
            } else if (r3.getTimeValue(-1573145462) > 18k.A0E(19I.A00(((C4642MXq) r19.get()).A00))) {
                onClickListener2 = this.A01;
            } else {
                onClickListener2 = null;
            }
            c2771LiJ2 = new C2771LiJ();
            c2771LiJ2.A02 = fbUserSession2;
            c2771LiJ2.A00 = null;
            c2771LiJ2.A01 = onClickListener2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            new 2Ae(r22.A0D);
            C3810Lz7 c3810Lz10 = new C3810Lz7();
            c3810Lz10.A01 = c2939Ll2.makeShallowCopy();
            c3810Lz10.A00 = c3433Lsz4.makeShallowCopy();
            if (r3 != null) {
                c2771LiJ2 = c2771LiJ;
            } else {
                c2771LiJ2 = c2771LiJ;
            }
            20X r5 = 1Rt.A02;
            C2772LiK c2772LiK4 = new C2772LiK();
            c2772LiK4.A02 = c3810Lz10;
            c2772LiK4.A00 = c2771LiJ2;
            c2772LiK4.A01 = r5;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2772LiK4;
        }
        timeValue = -1;
        timeValue2 = -1;
        if (r3 == null) {
            r14 = r3.A0g();
            if (r14 == null) {
                strA0U = r14.A0U();
                cachedTreeList = r14.getCachedTreeList(1445858595, 37K.class, -2008848902);
                cachedNullableString2 = null;
                if (!cachedTreeList.isEmpty()) {
                    dpyA0V = 18l.A0V(cachedTreeList);
                    while (dpyA0V.hasNext()) {
                        cachedNullableTree3 = ((3EZ) dpyA0V.next()).getCachedNullableTree(-612351174, 37K.class, -395518755);
                        if (cachedNullableTree3 != null) {
                            cachedNullableString2 = cachedNullableTree3.getCachedNullableString(1633468774);
                            break;
                        }
                    }
                }
                cachedNullableTree2 = r14.getCachedNullableTree(-1147692044, 37K.class, -1888075512);
                if (cachedNullableTree2 != null) {
                    cachedNullableString = cachedNullableTree2.getCachedNullableString(434280568);
                } else {
                    cachedNullableString = null;
                }
            }
            cachedNullableEnum3 = r3.getCachedNullableEnum(576854523, MGC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        }
        if (cachedNullableEnum3 == MGC.MESSAGING_APPOINTMENTS_WEBHOOK) {
            if (r3 != null) {
                cachedNullableString5 = r3.getCachedNullableString(1966247764);
                if (cachedNullableString5 != null) {
                    cachedNullableString = cachedNullableString5;
                }
                r15 = r3.A0g();
                if (r15 != null) {
                    timeZone = TimeZone.getTimeZone(cachedNullableString4);
                }
            }
        } else if (r3 != null) {
            r15 = r3.A0g();
            if (r15 != null) {
                timeZone = TimeZone.getTimeZone(cachedNullableString4);
            }
        }
        csz.A0p(timeZone);
        if (r3 != null) {
            cachedNullableString3 = r3.getCachedNullableString(1164250357);
        } else {
            cachedNullableString3 = null;
        }
        C3433Lsz c3433Lsz5 = new C3433Lsz();
        c3433Lsz5.A02 = fbUserSession2;
        c3433Lsz5.A01 = timeValue;
        c3433Lsz5.A00 = timeValue2;
        c3433Lsz5.A08 = true;
        c3433Lsz5.A07 = timeZone;
        c3433Lsz5.A04 = strA0U;
        c3433Lsz5.A05 = cachedNullableString2;
        c3433Lsz5.A06 = cachedNullableString3;
        c3433Lsz5.A03 = cachedNullableString;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (r3 != null) {
            onClickListener = null;
        } else {
            onClickListener = null;
        }
        c2771LiJ = new C2771LiJ();
        c2771LiJ.A02 = fbUserSession2;
        c2771LiJ.A00 = onClickListener;
        c2771LiJ.A01 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (r3 != null) {
            onClickListener2 = null;
        } else if (r3.getTimeValue(-1573145462) > 18k.A0E(19I.A00(((C4642MXq) r19.get()).A00))) {
            onClickListener2 = this.A01;
        } else {
            onClickListener2 = null;
        }
        c2771LiJ2 = new C2771LiJ();
        c2771LiJ2.A02 = fbUserSession2;
        c2771LiJ2.A00 = null;
        c2771LiJ2.A01 = onClickListener2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        new 2Ae(r22.A0D);
        C3810Lz7 c3810Lz11 = new C3810Lz7();
        c3810Lz11.A01 = c2939Ll2.makeShallowCopy();
        c3810Lz11.A00 = c3433Lsz5.makeShallowCopy();
        if (r3 != null) {
            c2771LiJ2 = c2771LiJ;
        } else {
            c2771LiJ2 = c2771LiJ;
        }
        20X r6 = 1Rt.A02;
        C2772LiK c2772LiK5 = new C2772LiK();
        c2772LiK5.A02 = c3810Lz11;
        c2772LiK5.A00 = c2771LiJ2;
        c2772LiK5.A01 = r6;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2772LiK5;
        cachedNullableString = null;
        strA0U = null;
        cachedNullableString2 = null;
        if (r3 == null) {
            cachedNullableEnum3 = null;
        } else {
            cachedNullableEnum3 = r3.getCachedNullableEnum(576854523, MGC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        }
        if (cachedNullableEnum3 == MGC.MESSAGING_APPOINTMENTS_WEBHOOK) {
            if (r3 != null) {
                cachedNullableString5 = r3.getCachedNullableString(1966247764);
                if (cachedNullableString5 != null) {
                    cachedNullableString = cachedNullableString5;
                }
                r15 = r3.A0g();
                if (r15 != null) {
                    timeZone = TimeZone.getTimeZone(cachedNullableString4);
                }
            }
        } else if (r3 != null) {
            r15 = r3.A0g();
            if (r15 != null) {
                timeZone = TimeZone.getTimeZone(cachedNullableString4);
            }
        }
        csz.A0p(timeZone);
        if (r3 != null) {
            cachedNullableString3 = r3.getCachedNullableString(1164250357);
        } else {
            cachedNullableString3 = null;
        }
        C3433Lsz c3433Lsz6 = new C3433Lsz();
        c3433Lsz6.A02 = fbUserSession2;
        c3433Lsz6.A01 = timeValue;
        c3433Lsz6.A00 = timeValue2;
        c3433Lsz6.A08 = true;
        c3433Lsz6.A07 = timeZone;
        c3433Lsz6.A04 = strA0U;
        c3433Lsz6.A05 = cachedNullableString2;
        c3433Lsz6.A06 = cachedNullableString3;
        c3433Lsz6.A03 = cachedNullableString;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (r3 != null) {
            onClickListener = null;
        } else {
            onClickListener = null;
        }
        c2771LiJ = new C2771LiJ();
        c2771LiJ.A02 = fbUserSession2;
        c2771LiJ.A00 = onClickListener;
        c2771LiJ.A01 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (r3 != null) {
            onClickListener2 = null;
        } else if (r3.getTimeValue(-1573145462) > 18k.A0E(19I.A00(((C4642MXq) r19.get()).A00))) {
            onClickListener2 = this.A01;
        } else {
            onClickListener2 = null;
        }
        c2771LiJ2 = new C2771LiJ();
        c2771LiJ2.A02 = fbUserSession2;
        c2771LiJ2.A00 = null;
        c2771LiJ2.A01 = onClickListener2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        new 2Ae(r22.A0D);
        C3810Lz7 c3810Lz12 = new C3810Lz7();
        c3810Lz12.A01 = c2939Ll2.makeShallowCopy();
        c3810Lz12.A00 = c3433Lsz6.makeShallowCopy();
        if (r3 != null) {
            c2771LiJ2 = c2771LiJ;
        } else {
            c2771LiJ2 = c2771LiJ;
        }
        20X r7 = 1Rt.A02;
        C2772LiK c2772LiK6 = new C2772LiK();
        c2772LiK6.A02 = c3810Lz12;
        c2772LiK6.A00 = c2771LiJ2;
        c2772LiK6.A01 = r7;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2772LiK6;
    }
}
