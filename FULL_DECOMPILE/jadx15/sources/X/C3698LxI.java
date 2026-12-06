package X;

import android.view.animation.Interpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.LinkedList;

/* JADX INFO: renamed from: X.LxI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3698LxI extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A02;

    public C3698LxI() {
        super("NTAnimationWrapperComponent");
    }

    public 1Jx A0w(1PS r4) {
        5T1 r1;
        Vln vln = this.A01;
        9Ae r2 = this.A02;
        Vln vlnCIu = vln.CIu(32);
        if (vlnCIu == null) {
            r1 = AbstractC4916Mdl.A00(r4);
            r1.A18(0);
            r1.A0z(0);
        } else {
            r1 = Ssq.A00(r4, vlnCIu, r2);
            r1.A1s(Integer.toString(vln.BH7()));
            r1.A1W(2mH.A02);
        }
        return r1.A22();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x007a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0117  */
    /* JADX WARN: Code duplicated, block: B:54:0x011e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0193  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b8  */
    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x00ec. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:62:0x0149. Please report as an issue. */
    public 1QY A0z(1PS r19) {
        int length;
        2mZ r8;
        7YF r0;
        Interpolator interpolator;
        Object objA01;
        int length2;
        7YF r1;
        Interpolator interpolator2;
        2mE r10;
        Vln vln = this.A01;
        9Ae r7 = this.A02;
        String string = Integer.toString(vln.BH7());
        int[] iArr = iSh.A05;
        LinkedList linkedList = new LinkedList();
        UNq.A00(r7);
        LinkedList linkedList2 = new LinkedList();
        int[] iArr2 = iSh.A05;
        int i = 0;
        do {
            int i2 = iArr2[i];
            Vln vlnCIu = vln.CIu(i2);
            if (vlnCIu != null) {
                61W[] r2 = (61W[]) iSh.A00.get(i2);
                1Qa r12 = 1QY.A07(string);
                r12.A07(r2);
                try {
                    length2 = vlnCIu.D9y(40, "DEFAULT").length();
                } catch (Exception unused) {
                    length2 = 0;
                }
                int i3 = vlnCIu.getInt(36, 400);
                int i4 = vlnCIu.getInt(35, 0);
                if (length2 == 6) {
                    r10 = new 2mE(((double) vlnCIu.BlD(43, 1.0f)) * 230.2d, ((double) vlnCIu.BlD(42, 1.0f)) * 22.0d);
                } else {
                    if (i3 > 0) {
                        String string2 = vlnCIu.getString(38);
                        if (string2 != null) {
                            try {
                                switch (string2.hashCode()) {
                                    case -1094383845:
                                        r1 = 7YF.A0A;
                                        interpolator2 = r1.value;
                                        if (interpolator2 != null) {
                                            r10 = new 2mZ(1QY.A00, i3);
                                        } else {
                                            r10 = new 2mZ(interpolator2, i3);
                                        }
                                        break;
                                    case -373408312:
                                        r1 = 7YF.A06;
                                        interpolator2 = r1.value;
                                        if (interpolator2 != null) {
                                            r10 = new 2mZ(1QY.A00, i3);
                                        } else {
                                            r10 = new 2mZ(interpolator2, i3);
                                        }
                                        break;
                                    case 46187548:
                                        r1 = 7YF.A0E;
                                        interpolator2 = r1.value;
                                        if (interpolator2 != null) {
                                            r10 = new 2mZ(1QY.A00, i3);
                                        } else {
                                            r10 = new 2mZ(interpolator2, i3);
                                        }
                                        break;
                                    case 433845240:
                                        r1 = 7YF.A0B;
                                        interpolator2 = r1.value;
                                        if (interpolator2 != null) {
                                            r10 = new 2mZ(1QY.A00, i3);
                                        } else {
                                            r10 = new 2mZ(interpolator2, i3);
                                        }
                                        break;
                                    case 679495104:
                                        r1 = 7YF.A09;
                                        interpolator2 = r1.value;
                                        if (interpolator2 != null) {
                                            r10 = new 2mZ(1QY.A00, i3);
                                        } else {
                                            r10 = new 2mZ(interpolator2, i3);
                                        }
                                        break;
                                    case 700483124:
                                        r1 = 7YF.A03;
                                        interpolator2 = r1.value;
                                        if (interpolator2 != null) {
                                            r10 = new 2mZ(1QY.A00, i3);
                                        } else {
                                            r10 = new 2mZ(interpolator2, i3);
                                        }
                                        break;
                                    case 992427359:
                                        r1 = 7YF.A02;
                                        interpolator2 = r1.value;
                                        if (interpolator2 != null) {
                                            r10 = new 2mZ(1QY.A00, i3);
                                        } else {
                                            r10 = new 2mZ(interpolator2, i3);
                                        }
                                        break;
                                    case 1017723090:
                                        r1 = 7YF.A04;
                                        interpolator2 = r1.value;
                                        if (interpolator2 != null) {
                                            r10 = new 2mZ(1QY.A00, i3);
                                        } else {
                                            r10 = new 2mZ(interpolator2, i3);
                                        }
                                        break;
                                    case 1309250283:
                                        r1 = 7YF.A07;
                                        interpolator2 = r1.value;
                                        if (interpolator2 != null) {
                                            r10 = new 2mZ(1QY.A00, i3);
                                        } else {
                                            r10 = new 2mZ(interpolator2, i3);
                                        }
                                        break;
                                    case 1484650785:
                                        r1 = 7YF.A05;
                                        interpolator2 = r1.value;
                                        if (interpolator2 != null) {
                                            r10 = new 2mZ(1QY.A00, i3);
                                        } else {
                                            r10 = new 2mZ(interpolator2, i3);
                                        }
                                        break;
                                    case 1941152375:
                                        r1 = 7YF.A0D;
                                        interpolator2 = r1.value;
                                        if (interpolator2 != null) {
                                            r10 = new 2mZ(1QY.A00, i3);
                                        } else {
                                            r10 = new 2mZ(interpolator2, i3);
                                        }
                                        break;
                                    case 1961581651:
                                        r1 = 7YF.A08;
                                        interpolator2 = r1.value;
                                        if (interpolator2 != null) {
                                            r10 = new 2mZ(1QY.A00, i3);
                                        } else {
                                            r10 = new 2mZ(interpolator2, i3);
                                        }
                                        break;
                                    default:
                                        r10 = new 2mZ(1QY.A00, i3);
                                        break;
                                }
                            } catch (Exception unused2) {
                            }
                        } else {
                            r10 = new 2mZ(1QY.A00, i3);
                        }
                    }
                    if (i4 > 0) {
                        r12 = new 1Qa(r12, i4);
                    }
                    linkedList2.add(r12);
                }
                ((3DM) r12).A02 = r10;
                if (i4 > 0) {
                    r12 = new 1Qa(r12, i4);
                }
                linkedList2.add(r12);
            }
            i++;
        } while (i < 7);
        if (!linkedList2.isEmpty()) {
            if (linkedList2.size() == 1) {
                objA01 = linkedList2.get(0);
            } else {
                1QY[] r3 = new 1QY[linkedList2.size()];
                linkedList2.toArray(r3);
                objA01 = 1QY.A01(r3);
            }
            if (objA01 != null) {
                linkedList.add(objA01);
            }
        }
        Vln vlnCIu2 = vln.CIu(43);
        Vln vlnCIu3 = vln.CIu(52);
        Vln vlnCIu4 = vln.CIu(44);
        1QY r4 = iSh.A00(vlnCIu2, r7, string, true);
        if (r4 != null) {
            linkedList.add(r4);
        }
        1QY r5 = iSh.A00(vlnCIu3, r7, string, false);
        if (r5 != null) {
            linkedList.add(r5);
        }
        if (vlnCIu4 != null) {
            UNq.A00(r7);
            try {
                length = vlnCIu4.D9y(38, "DEFAULT").length();
            } catch (Exception unused3) {
                length = 0;
            }
            1Qa r9 = new 85P();
            if (length != 6) {
                int i5 = vlnCIu4.getInt(36, 400);
                String string3 = vlnCIu4.getString(43);
                if (string3 != null) {
                    try {
                        switch (string3.hashCode()) {
                            case -1094383845:
                                r0 = 7YF.A0A;
                                interpolator = r0.value;
                                if (interpolator != null) {
                                    r8 = new 2mZ(1QY.A00, i5);
                                } else {
                                    r8 = new 2mZ(interpolator, i5);
                                }
                                break;
                            case -373408312:
                                r0 = 7YF.A06;
                                interpolator = r0.value;
                                if (interpolator != null) {
                                    r8 = new 2mZ(1QY.A00, i5);
                                } else {
                                    r8 = new 2mZ(interpolator, i5);
                                }
                                break;
                            case 46187548:
                                r0 = 7YF.A0E;
                                interpolator = r0.value;
                                if (interpolator != null) {
                                    r8 = new 2mZ(1QY.A00, i5);
                                } else {
                                    r8 = new 2mZ(interpolator, i5);
                                }
                                break;
                            case 433845240:
                                r0 = 7YF.A0B;
                                interpolator = r0.value;
                                if (interpolator != null) {
                                    r8 = new 2mZ(1QY.A00, i5);
                                } else {
                                    r8 = new 2mZ(interpolator, i5);
                                }
                                break;
                            case 679495104:
                                r0 = 7YF.A09;
                                interpolator = r0.value;
                                if (interpolator != null) {
                                    r8 = new 2mZ(1QY.A00, i5);
                                } else {
                                    r8 = new 2mZ(interpolator, i5);
                                }
                                break;
                            case 700483124:
                                r0 = 7YF.A03;
                                interpolator = r0.value;
                                if (interpolator != null) {
                                    r8 = new 2mZ(1QY.A00, i5);
                                } else {
                                    r8 = new 2mZ(interpolator, i5);
                                }
                                break;
                            case 992427359:
                                r0 = 7YF.A02;
                                interpolator = r0.value;
                                if (interpolator != null) {
                                    r8 = new 2mZ(1QY.A00, i5);
                                } else {
                                    r8 = new 2mZ(interpolator, i5);
                                }
                                break;
                            case 1017723090:
                                r0 = 7YF.A04;
                                interpolator = r0.value;
                                if (interpolator != null) {
                                    r8 = new 2mZ(1QY.A00, i5);
                                } else {
                                    r8 = new 2mZ(interpolator, i5);
                                }
                                break;
                            case 1309250283:
                                r0 = 7YF.A07;
                                interpolator = r0.value;
                                if (interpolator != null) {
                                    r8 = new 2mZ(1QY.A00, i5);
                                } else {
                                    r8 = new 2mZ(interpolator, i5);
                                }
                                break;
                            case 1484650785:
                                r0 = 7YF.A05;
                                interpolator = r0.value;
                                if (interpolator != null) {
                                    r8 = new 2mZ(1QY.A00, i5);
                                } else {
                                    r8 = new 2mZ(interpolator, i5);
                                }
                                break;
                            case 1941152375:
                                r0 = 7YF.A0D;
                                interpolator = r0.value;
                                if (interpolator != null) {
                                    r8 = new 2mZ(1QY.A00, i5);
                                } else {
                                    r8 = new 2mZ(interpolator, i5);
                                }
                                break;
                            case 1961581651:
                                r0 = 7YF.A08;
                                interpolator = r0.value;
                                if (interpolator != null) {
                                    r8 = new 2mZ(1QY.A00, i5);
                                } else {
                                    r8 = new 2mZ(interpolator, i5);
                                }
                                break;
                            default:
                                r8 = new 2mZ(1QY.A00, i5);
                                break;
                        }
                    } catch (Exception unused4) {
                    }
                } else {
                    r8 = new 2mZ(1QY.A00, i5);
                }
            } else {
                r8 = new 2mE(((double) vlnCIu4.BlD(42, 1.0f)) * 230.2d, ((double) vlnCIu4.BlD(41, 1.0f)) * 22.0d);
            }
            ((3DM) r9).A02 = r8;
            float fBlD = vlnCIu4.BlD(35, 0.0f);
            linkedList.add(fBlD > 0.0f ? new 1Qa(r9, (int) fBlD) : r9);
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        return linkedList.size() == 1 ? (1QY) linkedList.get(0) : 1QY.A01((1QY[]) linkedList.toArray(new 1QY[0]));
    }

    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
