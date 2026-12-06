package X;

import java.util.List;

/* JADX INFO: renamed from: X.MfJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5010MfJ {
    public static final 1Rt A00;
    public static final 1Rt A01;
    public static final 1Rt A02;
    public static final Fuk A03 = 3Bd.A00(QJa.A00);
    public static final Fuk A04 = 3Bd.A00((Object) null);

    static {
        20X r2 = 1Rt.A02;
        Float fA0i = ANR.A0i();
        A02 = 2QL.A0Q(r2, (1S9) null, (Float) null, fA0i, Float.valueOf(67.0f));
        A01 = 2QL.A0Q(r2, (1S9) null, (Float) null, fA0i, Float.valueOf(33.0f));
        Float fA0d = 7Bs.A0d();
        A00 = 2QL.A0Q(r2, (1S9) null, fA0d, fA0d, (Float) null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0118  */
    /* JADX WARN: Code duplicated, block: B:102:0x011c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x012c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0130  */
    /* JADX WARN: Code duplicated, block: B:112:0x0133  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:49:0x008e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:89:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ef A[PHI: r1
      0x00ef: PHI (r1v13 java.lang.String) = (r1v11 java.lang.String), (r1v14 java.lang.String) binds: [B:95:0x010c, B:90:0x00ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x010c  */
    /* JADX WARN: Code duplicated, block: B:96:0x010f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0113  */
    /* JADX WARN: Code duplicated, block: B:99:0x0116  */
    public static final C5159Mhy A00(C5159Mhy c5159Mhy, C5338Mmi c5338Mmi, boolean z) {
        boolean z2;
        boolean z3;
        Integer num;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        List list;
        long j;
        long j2;
        String str;
        String str2;
        if (!z) {
            return c5159Mhy;
        }
        boolean zA1U = 18m.A1U(c5159Mhy, c5338Mmi);
        AbstractC4520MSx abstractC4520MSx = c5338Mmi.A08;
        if (!csz.areEqual(abstractC4520MSx, C3910M4a.A00)) {
            csz.A0q(abstractC4520MSx, zA1U ? 1 : 0);
            if (!(abstractC4520MSx instanceof C3914M4e) && !(abstractC4520MSx instanceof M4Y)) {
                String str3 = c5338Mmi.A0K;
                if (str3 == null || QJX.A19(str3)) {
                    str3 = null;
                }
                String str4 = c5338Mmi.A0H;
                if (str4 == null || QJX.A19(str4)) {
                    str4 = null;
                }
                String str5 = c5338Mmi.A0G;
                String str6 = c5159Mhy.A04;
                boolean z8 = true;
                if (str6 != null && str5 != null) {
                    z2 = str5.equals(str6) ? false : true;
                }
                boolean z9 = (str3 == null || str3.equals(c5159Mhy.A06) || (c5159Mhy.A02 == 0Rv.A01 && !AbstractC4520MSx.A00(abstractC4520MSx) && !abstractC4520MSx.equals(C3913M4d.A00))) ? false : true;
                if (str4 != null && (z2 || !str4.equals(c5159Mhy.A05))) {
                    z3 = true;
                    if (abstractC4520MSx.equals(C3912M4c.A00)) {
                        num = 0Rv.A01;
                        if (z9) {
                            z4 = true;
                            if (c5159Mhy.A02 == 0Rv.A00) {
                            }
                        }
                        z5 = c5159Mhy.A09;
                        if (!z5 && str4 != null && str5 != null) {
                            z6 = str5.equals(str6) ? false : true;
                        }
                        if (!z3 && num == 0Rv.A01 && (c5159Mhy.A03 == null || c5159Mhy.A02 == 0Rv.A00 || (z2 && !z6))) {
                            z7 = true;
                            if (c5159Mhy.A02 != 0Rv.A00 || (str5 != null && !str5.equals(str6))) {
                            }
                            if (str4 != null) {
                                if (num != 0Rv.A00 || (!z7 && c5338Mmi.A0M.isEmpty())) {
                                    list = c5159Mhy.A08;
                                } else {
                                    list = c5338Mmi.A0M;
                                }
                                if (str5 == null) {
                                    if (!z8) {
                                        str5 = null;
                                        if (!z7) {
                                        }
                                    }
                                }
                                j = c5159Mhy.A00;
                                if (z7) {
                                    j++;
                                }
                                j2 = c5159Mhy.A01;
                                if (z4) {
                                    j2++;
                                }
                                if (abstractC4520MSx.equals(C3912M4c.A00) || z6) {
                                    z5 = false;
                                } else if (z7) {
                                    z5 = z8;
                                }
                                if (num == 0Rv.A01) {
                                    str = c5159Mhy.A07;
                                    if (str == null) {
                                        str = str3;
                                    }
                                } else if (str3 == null) {
                                    str = c5159Mhy.A07;
                                } else {
                                    str = str3;
                                }
                                if (num == 0Rv.A00) {
                                    str2 = c5159Mhy.A03;
                                    if (str4 == null) {
                                        str4 = c5159Mhy.A05;
                                    }
                                } else if (str4 == null) {
                                    str2 = c5159Mhy.A03;
                                    str4 = c5159Mhy.A05;
                                } else {
                                    str2 = str4;
                                }
                                return new C5159Mhy(num, str, str2, str5, str3, str4, list, j2, j, z5);
                            }
                            list = c5159Mhy.A08;
                            str5 = str6;
                            j = c5159Mhy.A00;
                            if (z7) {
                                j++;
                            }
                            j2 = c5159Mhy.A01;
                            if (z4) {
                                j2++;
                            }
                            if (abstractC4520MSx.equals(C3912M4c.A00)) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            if (num == 0Rv.A01) {
                                str = c5159Mhy.A07;
                                if (str == null) {
                                    str = str3;
                                }
                            } else if (str3 == null) {
                                str = c5159Mhy.A07;
                            } else {
                                str = str3;
                            }
                            if (num == 0Rv.A00) {
                                str2 = c5159Mhy.A03;
                                if (str4 == null) {
                                    str4 = c5159Mhy.A05;
                                }
                            } else if (str4 == null) {
                                str2 = c5159Mhy.A03;
                                str4 = c5159Mhy.A05;
                            } else {
                                str2 = str4;
                            }
                            return new C5159Mhy(num, str, str2, str5, str3, str4, list, j2, j, z5);
                        }
                        z7 = false;
                        z8 = false;
                        if (str4 != null) {
                            if (num != 0Rv.A00) {
                                list = c5159Mhy.A08;
                            } else {
                                list = c5159Mhy.A08;
                            }
                            if (str5 == null) {
                                if (!z8) {
                                    str5 = null;
                                    if (!z7) {
                                    }
                                }
                            }
                            j = c5159Mhy.A00;
                            if (z7) {
                                j++;
                            }
                            j2 = c5159Mhy.A01;
                            if (z4) {
                                j2++;
                            }
                            if (abstractC4520MSx.equals(C3912M4c.A00)) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            if (num == 0Rv.A01) {
                                str = c5159Mhy.A07;
                                if (str == null) {
                                    str = str3;
                                }
                            } else if (str3 == null) {
                                str = c5159Mhy.A07;
                            } else {
                                str = str3;
                            }
                            if (num == 0Rv.A00) {
                                str2 = c5159Mhy.A03;
                                if (str4 == null) {
                                    str4 = c5159Mhy.A05;
                                }
                            } else if (str4 == null) {
                                str2 = c5159Mhy.A03;
                                str4 = c5159Mhy.A05;
                            } else {
                                str2 = str4;
                            }
                            return new C5159Mhy(num, str, str2, str5, str3, str4, list, j2, j, z5);
                        }
                        list = c5159Mhy.A08;
                        str5 = str6;
                        j = c5159Mhy.A00;
                        if (z7) {
                            j++;
                        }
                        j2 = c5159Mhy.A01;
                        if (z4) {
                            j2++;
                        }
                        if (abstractC4520MSx.equals(C3912M4c.A00)) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        if (num == 0Rv.A01) {
                            str = c5159Mhy.A07;
                            if (str == null) {
                                str = str3;
                            }
                        } else if (str3 == null) {
                            str = c5159Mhy.A07;
                        } else {
                            str = str3;
                        }
                        if (num == 0Rv.A00) {
                            str2 = c5159Mhy.A03;
                            if (str4 == null) {
                                str4 = c5159Mhy.A05;
                            }
                        } else if (str4 == null) {
                            str2 = c5159Mhy.A03;
                            str4 = c5159Mhy.A05;
                        } else {
                            str2 = str4;
                        }
                        return new C5159Mhy(num, str, str2, str5, str3, str4, list, j2, j, z5);
                    }
                    z4 = false;
                    z5 = c5159Mhy.A09;
                    if (!z5) {
                    }
                    if (!z3) {
                        z7 = false;
                        z8 = false;
                    } else {
                        z7 = false;
                        z8 = false;
                    }
                    if (str4 != null) {
                        if (num != 0Rv.A00) {
                            list = c5159Mhy.A08;
                        } else {
                            list = c5159Mhy.A08;
                        }
                        if (str5 == null) {
                            if (!z8) {
                                str5 = null;
                                if (!z7) {
                                }
                            }
                        }
                        j = c5159Mhy.A00;
                        if (z7) {
                            j++;
                        }
                        j2 = c5159Mhy.A01;
                        if (z4) {
                            j2++;
                        }
                        if (abstractC4520MSx.equals(C3912M4c.A00)) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        if (num == 0Rv.A01) {
                            str = c5159Mhy.A07;
                            if (str == null) {
                                str = str3;
                            }
                        } else if (str3 == null) {
                            str = c5159Mhy.A07;
                        } else {
                            str = str3;
                        }
                        if (num == 0Rv.A00) {
                            str2 = c5159Mhy.A03;
                            if (str4 == null) {
                                str4 = c5159Mhy.A05;
                            }
                        } else if (str4 == null) {
                            str2 = c5159Mhy.A03;
                            str4 = c5159Mhy.A05;
                        } else {
                            str2 = str4;
                        }
                        return new C5159Mhy(num, str, str2, str5, str3, str4, list, j2, j, z5);
                    }
                    list = c5159Mhy.A08;
                    str5 = str6;
                    j = c5159Mhy.A00;
                    if (z7) {
                        j++;
                    }
                    j2 = c5159Mhy.A01;
                    if (z4) {
                        j2++;
                    }
                    if (abstractC4520MSx.equals(C3912M4c.A00)) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (num == 0Rv.A01) {
                        str = c5159Mhy.A07;
                        if (str == null) {
                            str = str3;
                        }
                    } else if (str3 == null) {
                        str = c5159Mhy.A07;
                    } else {
                        str = str3;
                    }
                    if (num == 0Rv.A00) {
                        str2 = c5159Mhy.A03;
                        if (str4 == null) {
                            str4 = c5159Mhy.A05;
                        }
                    } else if (str4 == null) {
                        str2 = c5159Mhy.A03;
                        str4 = c5159Mhy.A05;
                    } else {
                        str2 = str4;
                    }
                    return new C5159Mhy(num, str, str2, str5, str3, str4, list, j2, j, z5);
                }
                z3 = false;
                if (z9) {
                    num = 0Rv.A00;
                    z4 = true;
                    if (c5159Mhy.A02 == 0Rv.A00) {
                    }
                    z5 = c5159Mhy.A09;
                    if (!z5) {
                    }
                    if (!z3) {
                        z7 = false;
                        z8 = false;
                    } else {
                        z7 = false;
                        z8 = false;
                    }
                    if (str4 != null) {
                        if (num != 0Rv.A00) {
                            list = c5159Mhy.A08;
                        } else {
                            list = c5159Mhy.A08;
                        }
                        if (str5 == null) {
                            if (!z8) {
                                str5 = null;
                                if (!z7) {
                                }
                            }
                        }
                        j = c5159Mhy.A00;
                        if (z7) {
                            j++;
                        }
                        j2 = c5159Mhy.A01;
                        if (z4) {
                            j2++;
                        }
                        if (abstractC4520MSx.equals(C3912M4c.A00)) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        if (num == 0Rv.A01) {
                            str = c5159Mhy.A07;
                            if (str == null) {
                                str = str3;
                            }
                        } else if (str3 == null) {
                            str = c5159Mhy.A07;
                        } else {
                            str = str3;
                        }
                        if (num == 0Rv.A00) {
                            str2 = c5159Mhy.A03;
                            if (str4 == null) {
                                str4 = c5159Mhy.A05;
                            }
                        } else if (str4 == null) {
                            str2 = c5159Mhy.A03;
                            str4 = c5159Mhy.A05;
                        } else {
                            str2 = str4;
                        }
                        return new C5159Mhy(num, str, str2, str5, str3, str4, list, j2, j, z5);
                    }
                    list = c5159Mhy.A08;
                    str5 = str6;
                    j = c5159Mhy.A00;
                    if (z7) {
                        j++;
                    }
                    j2 = c5159Mhy.A01;
                    if (z4) {
                        j2++;
                    }
                    if (abstractC4520MSx.equals(C3912M4c.A00)) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (num == 0Rv.A01) {
                        str = c5159Mhy.A07;
                        if (str == null) {
                            str = str3;
                        }
                    } else if (str3 == null) {
                        str = c5159Mhy.A07;
                    } else {
                        str = str3;
                    }
                    if (num == 0Rv.A00) {
                        str2 = c5159Mhy.A03;
                        if (str4 == null) {
                            str4 = c5159Mhy.A05;
                        }
                    } else if (str4 == null) {
                        str2 = c5159Mhy.A03;
                        str4 = c5159Mhy.A05;
                    } else {
                        str2 = str4;
                    }
                    return new C5159Mhy(num, str, str2, str5, str3, str4, list, j2, j, z5);
                }
                num = (z3 && str3 == null && c5159Mhy.A02 != 0Rv.A00) ? 0Rv.A01 : c5159Mhy.A02;
                z4 = false;
                z5 = c5159Mhy.A09;
                if (!z5) {
                }
                if (!z3) {
                    z7 = false;
                    z8 = false;
                } else {
                    z7 = false;
                    z8 = false;
                }
                if (str4 != null) {
                    if (num != 0Rv.A00) {
                        list = c5159Mhy.A08;
                    } else {
                        list = c5159Mhy.A08;
                    }
                    if (str5 == null) {
                        if (!z8) {
                            str5 = null;
                            if (!z7) {
                            }
                        }
                    }
                    j = c5159Mhy.A00;
                    if (z7) {
                        j++;
                    }
                    j2 = c5159Mhy.A01;
                    if (z4) {
                        j2++;
                    }
                    if (abstractC4520MSx.equals(C3912M4c.A00)) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (num == 0Rv.A01) {
                        str = c5159Mhy.A07;
                        if (str == null) {
                            str = str3;
                        }
                    } else if (str3 == null) {
                        str = c5159Mhy.A07;
                    } else {
                        str = str3;
                    }
                    if (num == 0Rv.A00) {
                        str2 = c5159Mhy.A03;
                        if (str4 == null) {
                            str4 = c5159Mhy.A05;
                        }
                    } else if (str4 == null) {
                        str2 = c5159Mhy.A03;
                        str4 = c5159Mhy.A05;
                    } else {
                        str2 = str4;
                    }
                    return new C5159Mhy(num, str, str2, str5, str3, str4, list, j2, j, z5);
                }
                list = c5159Mhy.A08;
                str5 = str6;
                j = c5159Mhy.A00;
                if (z7) {
                    j++;
                }
                j2 = c5159Mhy.A01;
                if (z4) {
                    j2++;
                }
                if (abstractC4520MSx.equals(C3912M4c.A00)) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (num == 0Rv.A01) {
                    str = c5159Mhy.A07;
                    if (str == null) {
                        str = str3;
                    }
                } else if (str3 == null) {
                    str = c5159Mhy.A07;
                } else {
                    str = str3;
                }
                if (num == 0Rv.A00) {
                    str2 = c5159Mhy.A03;
                    if (str4 == null) {
                        str4 = c5159Mhy.A05;
                    }
                } else if (str4 == null) {
                    str2 = c5159Mhy.A03;
                    str4 = c5159Mhy.A05;
                } else {
                    str2 = str4;
                }
                return new C5159Mhy(num, str, str2, str5, str3, str4, list, j2, j, z5);
            }
        }
        return new C5159Mhy(null, null, null, null, null, null, QJa.A00, c5159Mhy.A01, c5159Mhy.A00, zA1U);
    }
}
