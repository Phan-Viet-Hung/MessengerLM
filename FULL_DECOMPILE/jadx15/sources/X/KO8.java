package X;

import android.content.Context;
import android.content.Intent;
import android.preference.Preference;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.audience.picker.MontageAudiencePickerActivity;
import com.facebook.messaging.msys.advancedcrypto.settingssurface.fragment.MessageExpirationSettingBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.google.common.util.concurrent.SettableFuture;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KO8 implements InterfaceC0674Knn {
    public final int $t;
    public final Object A00;

    public KO8(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:148:0x030a A[PHI: r0
      0x030a: PHI (r0v129 int) = (r0v128 int), (r0v130 int) binds: [B:145:0x0304, B:147:0x0308] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:194:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:196:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:198:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:200:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:203:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:204:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:205:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e6 A[PHI: r0
      0x00e6: PHI (r0v113 int) = (r0v112 int), (r0v131 int), (r0v132 int) binds: [B:52:0x00dd, B:54:0x00e0, B:56:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x01c5  */
    @Override // X.InterfaceC0674Knn
    public final void EtP(Object obj, View view) throws 0S4 {
        long j;
        long j2;
        long j3;
        int i;
        4aA r1;
        int i2;
        4aA r5;
        JH0 jh0;
        switch (this.$t) {
            case 0:
                csz.A0q(obj, 1);
                String str = (String) obj;
                J3E j3e = ((Itx) this.A00).A01.A00;
                0Jy r0 = j3e.A03;
                if (r0 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                if (str.equals(1cd.A00(((1cc) r0.get()).A00()))) {
                    return;
                }
                for (Integer num : 1cd.A00) {
                    if (str.equals(1cd.A00(num))) {
                        0Jy r2 = j3e.A03;
                        if (r2 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        1cc r3 = (1cc) r2.get();
                        5jn r4 = ANT.A0S(r3.A00);
                        r4.FOy(r3.A01, 1cd.A00(num));
                        r4.commit();
                        0Jy r6 = j3e.A03;
                        if (r6 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        Integer numA00 = ((1cc) r6.get()).A00();
                        0Jy r7 = j3e.A05;
                        if (r7 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        7LB r8 = (7LB) r7.get();
                        int iIntValue = numA00.intValue();
                        int i3 = 1;
                        if (iIntValue != 0) {
                            i3 = 2;
                            if (iIntValue != 2) {
                                i3 = 3;
                                i = iIntValue == 1 ? i3 : 0;
                            }
                        }
                        SettableFuture settableFutureA05 = 68W.A05();
                        MailboxFeature mailboxFeatureA0r = HqC.A0r(r8.A01);
                        Hqd hqdA00 = Hqd.A00(settableFutureA05, 127);
                        int i4 = 0;
                        5He r9 = mailboxFeatureA0r.mMailboxApiHandleMetaProvider.Amp(0);
                        MailboxFutureImpl mailboxFutureImplA05 = 390.A05(r9, hqdA00);
                        18m.A15(mailboxFutureImplA05, r9, new KUK(i, 1, mailboxFeatureA0r, mailboxFutureImplA05), false);
                        0Jy r10 = j3e.A02;
                        if (r10 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        Jyy jyy = (Jyy) r10.get();
                        FbUserSession fbUserSession = j3e.A00;
                        if (fbUserSession != null) {
                            0K2 r11 = 1Nf.A00(fbUserSession).A5Z(18j.A00(2824));
                            if (r11.isSampled()) {
                                r11.A9w("msgr_setting_accessibility_session_id", jyy.A01);
                                r11.A9w("msgr_setting_accessibilty_subsection_session_id", "");
                                4HW.A1L(r11, "accessibility_type", 0);
                                if (iIntValue != 0) {
                                    int i5 = 2;
                                    if (iIntValue != 2) {
                                        i5 = 3;
                                        i4 = 1;
                                        if (iIntValue != 1) {
                                            i4 = i5;
                                        }
                                    } else {
                                        i4 = i5;
                                    }
                                }
                                4HW.A1L(r11, "setting_value", i4);
                                r11.EAs();
                                return;
                            }
                            return;
                        }
                        18k.A1I();
                    }
                    break;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0o(obj);
                Fv3.A1Y(this.A00, obj);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0q(obj, 1);
                String str2 = (String) obj;
                FbUserSession fbUserSession2 = ((JgI) this.A00).A00.A00;
                if (fbUserSession2 != null) {
                    1c0 r12 = (1c0) 1DJ.A06(fbUserSession2, 114841);
                    if (str2.equals(1c3.A00(1c0.A00(r12, true)))) {
                        return;
                    }
                    for (Integer num2 : 1c3.A00) {
                        if (str2.equals(1c3.A00(num2))) {
                            r12.A01(num2);
                            return;
                        }
                    }
                    return;
                }
                18k.A1I();
                break;
                break;
            case 3:
                csz.A0o(obj);
                Preference preference = (Preference) this.A00;
                Preference.OnPreferenceChangeListener onPreferenceChangeListener = preference.getOnPreferenceChangeListener();
                if (onPreferenceChangeListener != null) {
                    onPreferenceChangeListener.onPreferenceChange(preference, obj);
                    return;
                }
                return;
            case 4:
                csz.A0o(obj);
                String str3 = (String) obj;
                J3W j3w = ((JlT) this.A00).A02;
                if (str3.equals(j3w.A07) && !"CUSTOM".equals(str3)) {
                    return;
                }
                b96 b96Var = (b96) 19I.A0F(j3w.A0N);
                if (b96Var == null) {
                    throw 001.A0Q("Required value was null.");
                }
                FbUserSession fbUserSession3 = j3w.A02;
                if (fbUserSession3 != null) {
                    Context context = j3w.getContext();
                    if (context == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    b6U b6u = (b6U) 19I.A0F(b96Var.A03);
                    if (!((1qZ) 19I.A0F(b6u.A01)).A01(fbUserSession3) || !((592) 19I.A0F(b6u.A00)).isConnected()) {
                        Fv5.A1X((7tO) 1FV.A01(context, 49334), 2132033022);
                        return;
                    }
                    j3w.A07 = str3;
                    j3w.A1s();
                    j3w.A1q();
                    if ("CUSTOM".equals(j3w.A07)) {
                        Context context2 = j3w.getContext();
                        if (context2 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        Serializable serializable = aXs.A02;
                        Intent intentA0K = 18k.A0K(context2, MontageAudiencePickerActivity.class);
                        intentA0K.putExtra("mode", serializable);
                        Context context3 = j3w.getContext();
                        if (context3 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        0e7.A09(context3, intentA0K);
                        return;
                    }
                    return;
                }
                18k.A1I();
                break;
            case 5:
                csz.A0q(obj, 1);
                Jk8 jk8 = ((ItT) this.A00).A00;
                Integer num3 = (Integer) obj;
                int iIntValue2 = num3.intValue();
                J3s j3s = jk8.A01;
                Integer num4 = j3s.A03;
                Integer numValueOf = num4 != null ? Integer.valueOf(2hm.A00(num4)) : null;
                if (numValueOf == null) {
                    j = 0;
                } else {
                    int iIntValue3 = numValueOf.intValue();
                    if (iIntValue3 == 0) {
                        j = 1;
                    } else if (iIntValue3 == 1) {
                        j = 2;
                    } else {
                        j = 0;
                    }
                }
                if (iIntValue2 == 0) {
                    j2 = 1;
                    j3 = 12;
                } else if (iIntValue2 == 1) {
                    j2 = 2;
                    j3 = 13;
                } else {
                    j2 = 0;
                    j3 = 0;
                }
                PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative((SqliteHolder) null, "AdvancedCrypto");
                csz.A0a(privacyContextNewPrivacyContextWithTransportKeyNative);
                JyK.A00(privacyContextNewPrivacyContextWithTransportKeyNative, j3, j2, j, 7L);
                Integer num5 = j3s.A03;
                if (num5 != null && 2hm.A00(num5) == iIntValue2) {
                    return;
                }
                AOI aoi = j3s.A00;
                if (aoi != null) {
                    ThreadKey threadKey = jk8.A00;
                    Integer numA01 = 2hm.A01(num3);
                    KUK kuk = new KUK(iIntValue2, 5, threadKey, j3s);
                    if (!threadKey.A18()) {
                        throw 18k.A0j();
                    }
                    PGa pGaA02 = AOI.A02(aoi);
                    if (!ThreadKey.A0i(threadKey)) {
                        throw 001.A0N();
                    }
                    26A r13 = (26A) 19I.A0F(pGaA02.A06);
                    long j4 = threadKey.A01;
                    int iA00 = 2hm.A00(numA01);
                    5He r14 = 18k.A0a(r13, 0);
                    37V r15 = 390.A06(r14);
                    int iA01 = 390.A01(r15, "runTamClientThreadUpdateGroupMemberAddMode");
                    18k.A1T(18m.A1L(r15, r14, new KUR(r15, r13, iA01, iA00, 2, j4)), iA01);
                    r15.A9g(kuk);
                    return;
                }
                csz.A0x("msysAdvancedCryptoMutationService");
                break;
            case 6:
                csz.A0q(obj, 1);
                Ji6 ji6 = (Ji6) this.A00;
                int iA02 = 001.A00(obj);
                J3w j3w2 = ji6.A00;
                if (9t8.A00(j3w2.requireContext())) {
                    IqX iqX = new IqX(iA02);
                    if (j3w2.getContext() != null) {
                        Yoq yoq = ((Hvq) j3w2.A06.getValue()).A06;
                        if (((IqX) yoq.getValue()).A00 != iqX.A00) {
                            yoq.G16(iqX);
                        }
                    }
                    j3w2.A04 = true;
                    return;
                }
                return;
            case 7:
                csz.A0o(obj);
                Ji5 ji5 = (Ji5) this.A00;
                int iA03 = 001.A00(obj);
                MessageExpirationSettingBottomSheetFragment messageExpirationSettingBottomSheetFragment = ji5.A00;
                if (9t8.A00(messageExpirationSettingBottomSheetFragment.requireContext())) {
                    IqX iqX2 = new IqX(iA03);
                    if (messageExpirationSettingBottomSheetFragment.getContext() != null) {
                        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                        Yoq yoq2 = ((Hvo) messageExpirationSettingBottomSheetFragment.A05.getValue()).A06;
                        if (((IqX) yoq2.getValue()).A00 != iqX2.A00) {
                            yoq2.G16(iqX2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                csz.A0o(obj);
                ((2Vu) this.A00).A05(HqW.A02(obj, 145));
                return;
            case 9:
                csz.A0q(obj, 1);
                Jj7 jj7 = ((IxR) this.A00).A03.A03;
                if (jj7 == null || !(obj instanceof String)) {
                    return;
                }
                String str4 = (String) obj;
                boolean zEquals = str4.equals("OFF");
                Jzb jzb = jj7.A00;
                if (zEquals) {
                    Jzb.A00(jzb.A00, jzb, true);
                } else {
                    Jzb.A01(7Yp.valueOf(str4), jzb, true);
                }
                19I.A0H(jzb.A02);
                Jxs.A00(jzb.A01, 7Yp.valueOf(str4), "account_settings");
                return;
            case 10:
                csz.A0o(obj);
                ((Iyw) this.A00).A09.A00((NotesAudienceControlType) obj);
                return;
            case 11:
                csz.A0o(obj);
                ((Iyw) this.A00).A09.A00((NotesAudienceControlType) obj);
                return;
            default:
                csz.A0o(obj);
                MZU mzu = ((Iyw) this.A00).A09;
                int iA04 = 001.A00(obj);
                C1790LFh c1790LFh = mzu.A00;
                c1790LFh.A01 = iA04;
                if (iA04 == 3) {
                    r1 = c1790LFh.A07;
                    if (r1 != null) {
                        i2 = 19;
                        r1.A07(i2);
                        r5 = c1790LFh.A07;
                        if (r5 != null) {
                            if (c1790LFh.A06 != null) {
                                2lG r16 = 2lG.A0n;
                                8eU r17 = c1790LFh.A05;
                                2lG r18 = c1790LFh.A04;
                                Long l = c1790LFh.A0D;
                                if (iA04 == 3) {
                                    jh0 = JH0.A02;
                                } else if (iA04 == 6) {
                                    jh0 = JH0.A01;
                                } else if (iA04 != 12) {
                                    jh0 = JH0.A04;
                                } else {
                                    jh0 = JH0.A03;
                                }
                                r5.A08((MHY) null, r16, r18, jh0, r17, l);
                                c1790LFh.A1j();
                                return;
                            }
                            18k.A1I();
                        } else {
                            csz.A0x("notesCreationLogger");
                        }
                    } else {
                        csz.A0x("notesCreationLogger");
                    }
                } else if (iA04 == 6) {
                    r1 = c1790LFh.A07;
                    if (r1 != null) {
                        i2 = 20;
                        r1.A07(i2);
                        r5 = c1790LFh.A07;
                        if (r5 != null) {
                            if (c1790LFh.A06 != null) {
                                2lG r19 = 2lG.A0n;
                                8eU r110 = c1790LFh.A05;
                                2lG r111 = c1790LFh.A04;
                                Long l2 = c1790LFh.A0D;
                                if (iA04 == 3) {
                                    jh0 = JH0.A02;
                                } else if (iA04 == 6) {
                                    jh0 = JH0.A01;
                                } else if (iA04 != 12) {
                                    jh0 = JH0.A04;
                                } else {
                                    jh0 = JH0.A03;
                                }
                                r5.A08((MHY) null, r19, r111, jh0, r110, l2);
                                c1790LFh.A1j();
                                return;
                            }
                            18k.A1I();
                        } else {
                            csz.A0x("notesCreationLogger");
                        }
                    } else {
                        csz.A0x("notesCreationLogger");
                    }
                } else if (iA04 == 12) {
                    r1 = c1790LFh.A07;
                    if (r1 != null) {
                        i2 = 21;
                        r1.A07(i2);
                        r5 = c1790LFh.A07;
                        if (r5 != null) {
                            if (c1790LFh.A06 != null) {
                                2lG r112 = 2lG.A0n;
                                8eU r113 = c1790LFh.A05;
                                2lG r114 = c1790LFh.A04;
                                Long l3 = c1790LFh.A0D;
                                if (iA04 == 3) {
                                    jh0 = JH0.A02;
                                } else if (iA04 == 6) {
                                    jh0 = JH0.A01;
                                } else if (iA04 != 12) {
                                    jh0 = JH0.A04;
                                } else {
                                    jh0 = JH0.A03;
                                }
                                r5.A08((MHY) null, r112, r114, jh0, r113, l3);
                                c1790LFh.A1j();
                                return;
                            }
                            18k.A1I();
                        } else {
                            csz.A0x("notesCreationLogger");
                        }
                    } else {
                        csz.A0x("notesCreationLogger");
                    }
                } else if (iA04 == 24) {
                    r1 = c1790LFh.A07;
                    if (r1 != null) {
                        i2 = 22;
                        r1.A07(i2);
                        r5 = c1790LFh.A07;
                        if (r5 != null) {
                            if (c1790LFh.A06 != null) {
                                2lG r115 = 2lG.A0n;
                                8eU r116 = c1790LFh.A05;
                                2lG r117 = c1790LFh.A04;
                                Long l4 = c1790LFh.A0D;
                                if (iA04 == 3) {
                                    jh0 = JH0.A02;
                                } else if (iA04 == 6) {
                                    jh0 = JH0.A01;
                                } else if (iA04 != 12) {
                                    jh0 = JH0.A04;
                                } else {
                                    jh0 = JH0.A03;
                                }
                                r5.A08((MHY) null, r115, r117, jh0, r116, l4);
                                c1790LFh.A1j();
                                return;
                            }
                            18k.A1I();
                        } else {
                            csz.A0x("notesCreationLogger");
                        }
                    } else {
                        csz.A0x("notesCreationLogger");
                    }
                } else {
                    r5 = c1790LFh.A07;
                    if (r5 != null) {
                        if (c1790LFh.A06 != null) {
                            2lG r118 = 2lG.A0n;
                            8eU r119 = c1790LFh.A05;
                            2lG r1110 = c1790LFh.A04;
                            Long l5 = c1790LFh.A0D;
                            if (iA04 == 3) {
                                jh0 = JH0.A02;
                            } else if (iA04 == 6) {
                                jh0 = JH0.A01;
                            } else if (iA04 != 12) {
                                jh0 = JH0.A04;
                            } else {
                                jh0 = JH0.A03;
                            }
                            r5.A08((MHY) null, r118, r1110, jh0, r119, l5);
                            c1790LFh.A1j();
                            return;
                        }
                        18k.A1I();
                    } else {
                        csz.A0x("notesCreationLogger");
                    }
                }
                break;
        }
        throw 0S4.createAndThrow();
    }
}
