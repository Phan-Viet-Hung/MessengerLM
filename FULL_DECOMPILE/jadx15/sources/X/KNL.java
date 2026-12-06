package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.events.events.ShowThread;
import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.rtc.interfaces.CallSurfaceLoggingParams;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNL implements InterfaceC0801Kpr {
    public final /* synthetic */ ImmersiveProfileBottomSheetFragment A00;
    public final /* synthetic */ KCO A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ Long A03;

    public KNL(ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment, KCO kco, ThreadKey threadKey, Long l) {
        this.A00 = immersiveProfileBottomSheetFragment;
        this.A02 = threadKey;
        this.A03 = l;
        this.A01 = kco;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:22:0x007e  */
    @Override // X.InterfaceC0801Kpr
    public void EOp() throws 0S4 {
        boolean z;
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = this.A00;
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        19I.A0H(immersiveProfileBottomSheetFragment.A07);
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession;
        8eU r4 = immersiveProfileBottomSheetFragment.A00;
        if (r4 == null) {
            HqA.A12();
        } else {
            2bM r5 = 2bM.A0R;
            2lG r3 = 2lG.A0H;
            User user = immersiveProfileBottomSheetFragment.A06;
            if (user == null) {
                csz.A0x("user");
            } else {
                long jA07 = 7Bs.A07(user);
                ThreadKey threadKey = immersiveProfileBottomSheetFragment.A04;
                if (threadKey == null) {
                    HqA.A11();
                } else {
                    HrL.A03(r3, r4, r5, fbUserSession, threadKey.A16(), jA07);
                    ImmersiveProfileBottomSheetFragment.A05(immersiveProfileBottomSheetFragment, "audio_call");
                    User user2 = immersiveProfileBottomSheetFragment.A06;
                    if (user2 != null) {
                        ThreadKey threadKeyA0X = ThreadKey.A0X(7Bs.A07(user2), 4HW.A0C(((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession));
                        long j = threadKeyA0X.A02;
                        if (j > 0) {
                            Hro hro = (Hro) 190.A03(114914);
                            if (!1WZ.A00(immersiveProfileBottomSheetFragment.requireContext())) {
                                z = 1yw.A00(immersiveProfileBottomSheetFragment.requireContext());
                            }
                            String strA02 = hro.A02(((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession, threadKeyA0X, z, false);
                            ((7o0) Fv3.A0v(immersiveProfileBottomSheetFragment, 98909)).A0F(immersiveProfileBottomSheetFragment.requireContext(), ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession, new 5QO(threadKeyA0X, (CallSurfaceLoggingParams) null, 18l.A0f(), strA02, (String) null, "profile_in_messenger", (String) null, (String) null, j, false, true, false, false));
                            return;
                        }
                        return;
                    }
                    csz.A0x("user");
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    @Override // X.InterfaceC0801Kpr
    public void EZn() {
        this.A00.A1O();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0801Kpr
    public void EdF() throws 0S4 {
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = this.A00;
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        User user = immersiveProfileBottomSheetFragment.A06;
        if (user == null) {
            csz.A0x("user");
        } else {
            if (Fv5.A1b(((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession, user.A18)) {
                19I.A0H(immersiveProfileBottomSheetFragment.A08);
                Jw6.A00(2lG.A0p, ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession);
            } else {
                19I.A0H(immersiveProfileBottomSheetFragment.A07);
                FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession;
                8eU r6 = immersiveProfileBottomSheetFragment.A00;
                if (r6 == null) {
                    HqA.A12();
                } else {
                    2bM r7 = 2bM.A0O;
                    2lG r5 = 2lG.A1Y;
                    User user2 = immersiveProfileBottomSheetFragment.A06;
                    if (user2 == null) {
                        csz.A0x("user");
                    } else {
                        long jA07 = 7Bs.A07(user2);
                        ThreadKey threadKey = immersiveProfileBottomSheetFragment.A04;
                        if (threadKey == null) {
                            HqA.A11();
                        } else {
                            HrL.A03(r5, r6, r7, fbUserSession, threadKey.A16(), jA07);
                        }
                    }
                }
            }
            ImmersiveProfileBottomSheetFragment.A05(immersiveProfileBottomSheetFragment, "view_profile");
            Htp htp = (Htp) 190.A03(115005);
            FbUserSession fbUserSession2 = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession;
            Context context = immersiveProfileBottomSheetFragment.getContext();
            User user3 = immersiveProfileBottomSheetFragment.A06;
            if (user3 != null) {
                htp.A03(context, immersiveProfileBottomSheetFragment.getParentFragmentManager(), fbUserSession2, this.A02, user3, new ContextualProfileLoggingData((ThreadKey) null, RegularImmutableMap.A03, "", "button", true));
                return;
            }
            csz.A0x("user");
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x01df  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x0212  */
    /* JADX WARN: Code duplicated, block: B:81:0x0225  */
    /* JADX WARN: Code duplicated, block: B:86:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:88:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:90:0x02bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:92:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:97:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:99:0x02d3 A[ORIG_RETURN, RETURN] */
    @Override // X.InterfaceC0801Kpr
    public void EgQ(2Vu r40, 2Vu r41) throws 0S4 {
        int i;
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment;
        8eU r6;
        int iOrdinal;
        1BH r7;
        2SG r8;
        User user;
        8d2 r2;
        int iOrdinal2;
        K4z k4z = (K4z) 190.A03(115218);
        KNC knc = new KNC(r40, r41);
        int iOrdinal3 = ((1BH) r40.getValue()).ordinal();
        if (iOrdinal3 == 5) {
            i = 69;
            ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment2 = this.A00;
            Gq9 gq9 = MigBottomSheetDialogFragment.A00;
            19I.A0H(immersiveProfileBottomSheetFragment2.A07);
            FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment2).fbUserSession;
            8eU r9 = immersiveProfileBottomSheetFragment2.A00;
            if (r9 == null) {
                csz.A0x("entryPoint");
            } else {
                2bM r20 = 2bM.A0R;
                2lG r18 = 2lG.A05;
                User user2 = immersiveProfileBottomSheetFragment2.A06;
                if (user2 == null) {
                    csz.A0x("user");
                } else {
                    long jA07 = 7Bs.A07(user2);
                    ThreadKey threadKey = immersiveProfileBottomSheetFragment2.A04;
                    if (threadKey == null) {
                        csz.A0x("threadKey");
                    } else {
                        HrL.A03(r18, r9, r20, fbUserSession, threadKey.A16(), jA07);
                        ImmersiveProfileBottomSheetFragment.A05(immersiveProfileBottomSheetFragment2, "add_friend");
                        FbUserSession fbUserSession2 = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment2).fbUserSession;
                        Context contextRequireContext = immersiveProfileBottomSheetFragment2.requireContext();
                        User user3 = immersiveProfileBottomSheetFragment2.A06;
                        if (user3 == null) {
                            csz.A0x("user");
                        } else {
                            k4z.A04(contextRequireContext, 2bL.A0D, 2bM.A0p, fbUserSession2, (InterfaceC0670Knj) null, knc, new KNG(immersiveProfileBottomSheetFragment2, 0), user3, "MESSENGER_IMMERSIVE_PROFILE", false);
                            if (!4HX.A1X(r41)) {
                                return;
                            }
                            immersiveProfileBottomSheetFragment = this.A00;
                            Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                            r6 = immersiveProfileBottomSheetFragment.A00;
                            if (r6 == null) {
                                csz.A0x("entryPoint");
                            } else {
                                iOrdinal = r6.ordinal();
                                if (iOrdinal != 73) {
                                    r7 = (1BH) r40.getValue();
                                    r8 = (2SG) Fv3.A0v(immersiveProfileBottomSheetFragment, 147624);
                                    user = immersiveProfileBottomSheetFragment.A06;
                                    if (user != null) {
                                        r2 = r8.A02(HqA.A0u(user));
                                        if (r2 != null) {
                                            iOrdinal2 = r7.ordinal();
                                            if (iOrdinal2 == 5) {
                                                r7 = 1BH.A05;
                                            } else if (iOrdinal2 == 3) {
                                                r7 = 1BH.A01;
                                            } else if (iOrdinal2 != 4) {
                                                r7 = 1BH.A03;
                                            } else {
                                                r7 = 1BH.A03;
                                            }
                                            r8.G3V(r2, 8d2.A01(r2, r7));
                                            return;
                                        }
                                        return;
                                    }
                                    csz.A0x("user");
                                } else {
                                    r7 = (1BH) r40.getValue();
                                    r8 = (2SG) Fv3.A0v(immersiveProfileBottomSheetFragment, 147624);
                                    user = immersiveProfileBottomSheetFragment.A06;
                                    if (user != null) {
                                        r2 = r8.A02(HqA.A0u(user));
                                        if (r2 != null) {
                                            iOrdinal2 = r7.ordinal();
                                            if (iOrdinal2 == 5) {
                                                r7 = 1BH.A05;
                                            } else if (iOrdinal2 == 3) {
                                                r7 = 1BH.A01;
                                            } else if (iOrdinal2 != 4) {
                                                r7 = 1BH.A03;
                                            } else {
                                                r7 = 1BH.A03;
                                            }
                                            r8.G3V(r2, 8d2.A01(r2, r7));
                                            return;
                                        }
                                        return;
                                    }
                                    csz.A0x("user");
                                }
                            }
                        }
                    }
                }
            }
        } else if (iOrdinal3 == 3) {
            i = 69;
            ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment3 = this.A00;
            Gq9 gq11 = MigBottomSheetDialogFragment.A00;
            19I.A0H(immersiveProfileBottomSheetFragment3.A07);
            FbUserSession fbUserSession3 = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment3).fbUserSession;
            8eU r10 = immersiveProfileBottomSheetFragment3.A00;
            if (r10 == null) {
                csz.A0x("entryPoint");
            } else {
                2bM r21 = 2bM.A0R;
                2lG r19 = 2lG.A0Z;
                User user4 = immersiveProfileBottomSheetFragment3.A06;
                if (user4 == null) {
                    csz.A0x("user");
                } else {
                    long jA08 = 7Bs.A07(user4);
                    ThreadKey threadKey2 = immersiveProfileBottomSheetFragment3.A04;
                    if (threadKey2 == null) {
                        csz.A0x("threadKey");
                    } else {
                        HrL.A03(r19, r10, r21, fbUserSession3, threadKey2.A16(), jA08);
                        ImmersiveProfileBottomSheetFragment.A05(immersiveProfileBottomSheetFragment3, "accept_friend");
                        KNG kng = new KNG(immersiveProfileBottomSheetFragment3, 2);
                        FbUserSession fbUserSession4 = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment3).fbUserSession;
                        0YG parentFragmentManager = immersiveProfileBottomSheetFragment3.getParentFragmentManager();
                        User user5 = immersiveProfileBottomSheetFragment3.A06;
                        if (user5 == null) {
                            csz.A0x("user");
                        } else {
                            k4z.A07(parentFragmentManager, gcT.A01, 2bL.A0D, 2bM.A0p, fbUserSession4, knc, kng, user5, (JuB) null, false);
                            if (!4HX.A1X(r41)) {
                                return;
                            }
                            immersiveProfileBottomSheetFragment = this.A00;
                            Gq9 gq12 = MigBottomSheetDialogFragment.A00;
                            r6 = immersiveProfileBottomSheetFragment.A00;
                            if (r6 == null) {
                                csz.A0x("entryPoint");
                            } else {
                                iOrdinal = r6.ordinal();
                                if (iOrdinal != 73) {
                                    r7 = (1BH) r40.getValue();
                                    r8 = (2SG) Fv3.A0v(immersiveProfileBottomSheetFragment, 147624);
                                    user = immersiveProfileBottomSheetFragment.A06;
                                    if (user != null) {
                                        r2 = r8.A02(HqA.A0u(user));
                                        if (r2 != null) {
                                            iOrdinal2 = r7.ordinal();
                                            if (iOrdinal2 == 5) {
                                                r7 = 1BH.A05;
                                            } else if (iOrdinal2 == 3) {
                                                r7 = 1BH.A01;
                                            } else if (iOrdinal2 != 4) {
                                                r7 = 1BH.A03;
                                            } else {
                                                r7 = 1BH.A03;
                                            }
                                            r8.G3V(r2, 8d2.A01(r2, r7));
                                            return;
                                        }
                                        return;
                                    }
                                    csz.A0x("user");
                                } else {
                                    r7 = (1BH) r40.getValue();
                                    r8 = (2SG) Fv3.A0v(immersiveProfileBottomSheetFragment, 147624);
                                    user = immersiveProfileBottomSheetFragment.A06;
                                    if (user != null) {
                                        r2 = r8.A02(HqA.A0u(user));
                                        if (r2 != null) {
                                            iOrdinal2 = r7.ordinal();
                                            if (iOrdinal2 == 5) {
                                                r7 = 1BH.A05;
                                            } else if (iOrdinal2 == 3) {
                                                r7 = 1BH.A01;
                                            } else if (iOrdinal2 != 4) {
                                                r7 = 1BH.A03;
                                            } else {
                                                r7 = 1BH.A03;
                                            }
                                            r8.G3V(r2, 8d2.A01(r2, r7));
                                            return;
                                        }
                                        return;
                                    }
                                    csz.A0x("user");
                                }
                            }
                        }
                    }
                }
            }
        } else if (iOrdinal3 != 4) {
            if (iOrdinal3 == 2) {
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment4 = this.A00;
                Gq9 gq13 = MigBottomSheetDialogFragment.A00;
                19I.A0H(immersiveProfileBottomSheetFragment4.A07);
                FbUserSession fbUserSession5 = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment4).fbUserSession;
                8eU r0 = immersiveProfileBottomSheetFragment4.A00;
                if (r0 == null) {
                    csz.A0x("entryPoint");
                } else {
                    2bM r22 = 2bM.A0R;
                    2lG r110 = 2lG.A25;
                    User user6 = immersiveProfileBottomSheetFragment4.A06;
                    if (user6 == null) {
                        csz.A0x("user");
                    } else {
                        long jA09 = 7Bs.A07(user6);
                        ThreadKey threadKey3 = immersiveProfileBottomSheetFragment4.A04;
                        if (threadKey3 == null) {
                            csz.A0x("threadKey");
                        } else {
                            HrL.A03(r110, r0, r22, fbUserSession5, threadKey3.A16(), jA09);
                            ImmersiveProfileBottomSheetFragment.A05(immersiveProfileBottomSheetFragment4, "unfriend");
                            FbUserSession fbUserSession6 = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment4).fbUserSession;
                            0YG parentFragmentManager2 = immersiveProfileBottomSheetFragment4.getParentFragmentManager();
                            User user7 = immersiveProfileBottomSheetFragment4.A06;
                            if (user7 == null) {
                                csz.A0x("user");
                            } else {
                                k4z.A08(parentFragmentManager2, 2bL.A0D, 2bM.A0p, fbUserSession6, knc, 7Bs.A07(user7), false);
                            }
                        }
                    }
                }
            }
            i = 69;
            if (!4HX.A1X(r41)) {
                return;
            }
            immersiveProfileBottomSheetFragment = this.A00;
            Gq9 gq14 = MigBottomSheetDialogFragment.A00;
            r6 = immersiveProfileBottomSheetFragment.A00;
            if (r6 == null) {
                csz.A0x("entryPoint");
            } else {
                iOrdinal = r6.ordinal();
                if (iOrdinal != 73 || iOrdinal == i || iOrdinal == 72 || iOrdinal == 68) {
                    r7 = (1BH) r40.getValue();
                    r8 = (2SG) Fv3.A0v(immersiveProfileBottomSheetFragment, 147624);
                    user = immersiveProfileBottomSheetFragment.A06;
                    if (user != null) {
                        r2 = r8.A02(HqA.A0u(user));
                        if (r2 != null) {
                            iOrdinal2 = r7.ordinal();
                            if (iOrdinal2 == 5) {
                                r7 = 1BH.A05;
                            } else if (iOrdinal2 == 3) {
                                r7 = 1BH.A01;
                            } else if (iOrdinal2 != 4 || iOrdinal2 == 2) {
                                r7 = 1BH.A03;
                            }
                            r8.G3V(r2, 8d2.A01(r2, r7));
                            return;
                        }
                        return;
                    }
                    csz.A0x("user");
                } else {
                    if (iOrdinal != 15) {
                        return;
                    }
                    2PM r14 = (2PM) Fv3.A0v(immersiveProfileBottomSheetFragment, 147625);
                    User user8 = immersiveProfileBottomSheetFragment.A06;
                    if (user8 != null) {
                        OIO oio = (OIO) QJb.A13(r14.A09(user8.A18), 0);
                        if (oio != null) {
                            Integer num = 0Rv.A01;
                            String str = oio.A0E;
                            String str2 = oio.A0A;
                            String str3 = oio.A0B;
                            boolean z = oio.A0I;
                            int i2 = oio.A00;
                            String str4 = oio.A0D;
                            List list = oio.A0G;
                            List list2 = oio.A0H;
                            long j = oio.A01;
                            String str5 = oio.A07;
                            Boolean bool = oio.A03;
                            Long l = oio.A06;
                            Long l2 = oio.A05;
                            boolean z2 = oio.A0K;
                            String str6 = oio.A08;
                            String str7 = oio.A09;
                            String str8 = oio.A0F;
                            String str9 = oio.A0C;
                            boolean z3 = oio.A0J;
                            9dg r1 = oio.A02;
                            csz.A0q(str, 0);
                            csz.A0o(str2);
                            csz.A0k(list);
                            csz.A0l(list2);
                            r14.A0E(oio, new OIO(r1, bool, num, l, l2, str, str2, str3, str4, str5, str6, str7, str8, str9, list, list2, i2, j, z, z2, z3));
                            return;
                        }
                        return;
                    }
                    csz.A0x("user");
                }
            }
        } else {
            ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment5 = this.A00;
            Gq9 gq15 = MigBottomSheetDialogFragment.A00;
            19I.A0H(immersiveProfileBottomSheetFragment5.A07);
            FbUserSession fbUserSession7 = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment5).fbUserSession;
            8eU r11 = immersiveProfileBottomSheetFragment5.A00;
            if (r11 == null) {
                csz.A0x("entryPoint");
            } else {
                2bM r23 = 2bM.A0R;
                2lG r111 = 2lG.A0P;
                User user9 = immersiveProfileBottomSheetFragment5.A06;
                if (user9 == null) {
                    csz.A0x("user");
                } else {
                    long jA010 = 7Bs.A07(user9);
                    ThreadKey threadKey4 = immersiveProfileBottomSheetFragment5.A04;
                    if (threadKey4 == null) {
                        csz.A0x("threadKey");
                    } else {
                        HrL.A03(r111, r11, r23, fbUserSession7, threadKey4.A16(), jA010);
                        ImmersiveProfileBottomSheetFragment.A05(immersiveProfileBottomSheetFragment5, "cancel_friend_request");
                        FbUserSession fbUserSession8 = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment5).fbUserSession;
                        Context contextRequireContext2 = immersiveProfileBottomSheetFragment5.requireContext();
                        User user10 = immersiveProfileBottomSheetFragment5.A06;
                        if (user10 == null) {
                            csz.A0x("user");
                        } else {
                            KNG kng2 = new KNG(immersiveProfileBottomSheetFragment5, 1);
                            i = 69;
                            k4z.A03(contextRequireContext2, 2bL.A0D, 2bM.A0p, fbUserSession8, (InterfaceC0670Knj) null, knc, kng2, user10, "MESSENGER_IMMERSIVE_PROFILE", false);
                            if (!4HX.A1X(r41)) {
                                return;
                            }
                            immersiveProfileBottomSheetFragment = this.A00;
                            Gq9 gq16 = MigBottomSheetDialogFragment.A00;
                            r6 = immersiveProfileBottomSheetFragment.A00;
                            if (r6 == null) {
                                csz.A0x("entryPoint");
                            } else {
                                iOrdinal = r6.ordinal();
                                if (iOrdinal != 73) {
                                    r7 = (1BH) r40.getValue();
                                    r8 = (2SG) Fv3.A0v(immersiveProfileBottomSheetFragment, 147624);
                                    user = immersiveProfileBottomSheetFragment.A06;
                                    if (user != null) {
                                        r2 = r8.A02(HqA.A0u(user));
                                        if (r2 != null) {
                                            iOrdinal2 = r7.ordinal();
                                            if (iOrdinal2 == 5) {
                                                r7 = 1BH.A05;
                                            } else if (iOrdinal2 == 3) {
                                                r7 = 1BH.A01;
                                            } else if (iOrdinal2 != 4) {
                                                r7 = 1BH.A03;
                                            } else {
                                                r7 = 1BH.A03;
                                            }
                                            r8.G3V(r2, 8d2.A01(r2, r7));
                                            return;
                                        }
                                        return;
                                    }
                                    csz.A0x("user");
                                } else {
                                    r7 = (1BH) r40.getValue();
                                    r8 = (2SG) Fv3.A0v(immersiveProfileBottomSheetFragment, 147624);
                                    user = immersiveProfileBottomSheetFragment.A06;
                                    if (user != null) {
                                        r2 = r8.A02(HqA.A0u(user));
                                        if (r2 != null) {
                                            iOrdinal2 = r7.ordinal();
                                            if (iOrdinal2 == 5) {
                                                r7 = 1BH.A05;
                                            } else if (iOrdinal2 == 3) {
                                                r7 = 1BH.A01;
                                            } else if (iOrdinal2 != 4) {
                                                r7 = 1BH.A03;
                                            } else {
                                                r7 = 1BH.A03;
                                            }
                                            r8.G3V(r2, 8d2.A01(r2, r7));
                                            return;
                                        }
                                        return;
                                    }
                                    csz.A0x("user");
                                }
                            }
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0801Kpr
    public void EpD() throws 0S4 {
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = this.A00;
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        19I.A0H(immersiveProfileBottomSheetFragment.A07);
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession;
        8eU r6 = immersiveProfileBottomSheetFragment.A00;
        if (r6 == null) {
            HqA.A12();
        } else {
            2bM r7 = 2bM.A0R;
            2lG r5 = 2lG.A1K;
            User user = immersiveProfileBottomSheetFragment.A06;
            if (user == null) {
                csz.A0x("user");
            } else {
                long jA07 = 7Bs.A07(user);
                ThreadKey threadKey = immersiveProfileBottomSheetFragment.A04;
                if (threadKey != null) {
                    HrL.A03(r5, r6, r7, fbUserSession, threadKey.A16(), jA07);
                    ImmersiveProfileBottomSheetFragment.A05(immersiveProfileBottomSheetFragment, "message");
                    ThreadKey threadKey2 = this.A02;
                    5mI r2 = new 5mI();
                    r2.A00(threadKey2);
                    r2.A0H = 7HF.A0p;
                    ThreadViewParams threadViewParams = new ThreadViewParams(r2);
                    2LR.A00(((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession, immersiveProfileBottomSheetFragment.requireContext());
                    ShowThread showThread = new ShowThread(threadViewParams, (Boolean) null, (String) null, (String) null, 18l.A03(threadKey2), false, false);
                    51U r3 = 51U.A00();
                    r3.A00 = immersiveProfileBottomSheetFragment.requireContext();
                    r3.A0C = threadKey2.A07.toString();
                    r3.A09 = "IMMERSIVE_PROFILE";
                    2LR.A02(r3, showThread);
                    if (this.A03 == null) {
                        User user2 = immersiveProfileBottomSheetFragment.A06;
                        if (user2 == null) {
                            csz.A0x("user");
                        } else if (user2.A07() || user2.A08()) {
                            8eX r4 = 8eV.A00(HqA.A02(immersiveProfileBottomSheetFragment, 148768), immersiveProfileBottomSheetFragment.getParentFragmentManager(), (2SG) Fv3.A0v(immersiveProfileBottomSheetFragment, 147624));
                            User user3 = immersiveProfileBottomSheetFragment.A06;
                            if (user3 != null) {
                                r4.A05(((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession, HqA.A0u(user3));
                                return;
                            }
                            csz.A0x("user");
                        }
                    }
                    ((K45) Fv6.A13(immersiveProfileBottomSheetFragment, 115305)).A05(((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession, threadKey2, "immersive profile");
                    return;
                }
                HqA.A11();
            }
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:33:0x0091 A[PHI: r0 r1 r6 r7 r8 r9 r11
      0x0091: PHI (r0v4 com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment) = 
      (r0v3 com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment)
      (r0v3 com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment)
      (r0v8 com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment)
     binds: [B:31:0x008b, B:23:0x006d, B:13:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0091: PHI (r1v6 com.facebook.messaging.model.threadkey.ThreadKey) = 
      (r1v3 com.facebook.messaging.model.threadkey.ThreadKey)
      (r1v5 com.facebook.messaging.model.threadkey.ThreadKey)
      (r1v15 com.facebook.messaging.model.threadkey.ThreadKey)
     binds: [B:31:0x008b, B:23:0x006d, B:13:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0091: PHI (r6v2 X.2lG) = (r6v0 X.2lG), (r6v1 X.2lG), (r6v3 X.2lG) binds: [B:31:0x008b, B:23:0x006d, B:13:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0091: PHI (r7v1 X.8eU) = (r7v0 X.8eU), (r7v0 X.8eU), (r7v2 X.8eU) binds: [B:31:0x008b, B:23:0x006d, B:13:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0091: PHI (r8v2 X.2bM) = (r8v0 X.2bM), (r8v1 X.2bM), (r8v3 X.2bM) binds: [B:31:0x008b, B:23:0x006d, B:13:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0091: PHI (r9v1 com.facebook.auth.usersession.FbUserSession) = 
      (r9v0 com.facebook.auth.usersession.FbUserSession)
      (r9v0 com.facebook.auth.usersession.FbUserSession)
      (r9v2 com.facebook.auth.usersession.FbUserSession)
     binds: [B:31:0x008b, B:23:0x006d, B:13:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0091: PHI (r11v2 long) = (r11v0 long), (r11v1 long), (r11v3 long) binds: [B:31:0x008b, B:23:0x006d, B:13:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00af  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC0801Kpr
    public void F4D(String str) throws 0S4 {
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment;
        FbUserSession fbUserSession;
        8eU r7;
        2bM r8;
        2lG r6;
        long jA07;
        ThreadKey threadKey;
        Bundle bundleA06;
        User user;
        I0L i0l;
        08j r2;
        View view;
        if (str.equals("SEE_MORE_MUTUAL_FRIENDS_PAGE")) {
            immersiveProfileBottomSheetFragment = this.A00;
            Gq9 gq9 = MigBottomSheetDialogFragment.A00;
            19I.A0H(immersiveProfileBottomSheetFragment.A07);
            fbUserSession = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession;
            r7 = immersiveProfileBottomSheetFragment.A00;
            if (r7 == null) {
                csz.A0x("entryPoint");
            } else {
                r8 = 2bM.A0S;
                r6 = 2lG.A1Q;
                User user2 = immersiveProfileBottomSheetFragment.A06;
                if (user2 == null) {
                    csz.A0x("user");
                } else {
                    jA07 = 7Bs.A07(user2);
                    threadKey = immersiveProfileBottomSheetFragment.A04;
                    if (threadKey == null) {
                        csz.A0x("threadKey");
                    } else {
                        HrL.A03(r6, r7, r8, fbUserSession, threadKey.A16(), jA07);
                        ImmersiveProfileBottomSheetFragment.A05(immersiveProfileBottomSheetFragment, "see_more_details");
                        bundleA06 = 001.A06();
                        bundleA06.putString("entry_point", str);
                        user = immersiveProfileBottomSheetFragment.A06;
                        if (user != null) {
                            bundleA06.putString("userId", user.A18);
                            i0l = new I0L();
                            i0l.setArguments(bundleA06);
                            r2 = HqC.A0E(immersiveProfileBottomSheetFragment);
                            view = ((Fragment) immersiveProfileBottomSheetFragment).mView;
                            if (view != null) {
                                r2.A0R(i0l, "ImmersiveProfileSeeMoreFragment", view.getId());
                                r2.A0X("ImmersiveProfileSeeMoreFragment");
                                r2.A06();
                                return;
                            }
                            return;
                        }
                        csz.A0x("user");
                    }
                }
            }
        } else {
            boolean zEquals = str.equals("SEE_MORE_MUTUAL_GROUP_CHATS_PAGE");
            immersiveProfileBottomSheetFragment = this.A00;
            Gq9 gq10 = MigBottomSheetDialogFragment.A00;
            19I.A0H(immersiveProfileBottomSheetFragment.A07);
            fbUserSession = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession;
            r7 = immersiveProfileBottomSheetFragment.A00;
            if (zEquals) {
                if (r7 == null) {
                    csz.A0x("entryPoint");
                } else {
                    r8 = 2bM.A0Q;
                    r6 = 2lG.A0z;
                    User user3 = immersiveProfileBottomSheetFragment.A06;
                    if (user3 == null) {
                        csz.A0x("user");
                    } else {
                        jA07 = 7Bs.A07(user3);
                        threadKey = immersiveProfileBottomSheetFragment.A04;
                        if (threadKey == null) {
                            csz.A0x("threadKey");
                        } else {
                            HrL.A03(r6, r7, r8, fbUserSession, threadKey.A16(), jA07);
                            ImmersiveProfileBottomSheetFragment.A05(immersiveProfileBottomSheetFragment, "see_more_details");
                            bundleA06 = 001.A06();
                            bundleA06.putString("entry_point", str);
                            user = immersiveProfileBottomSheetFragment.A06;
                            if (user != null) {
                                bundleA06.putString("userId", user.A18);
                                i0l = new I0L();
                                i0l.setArguments(bundleA06);
                                r2 = HqC.A0E(immersiveProfileBottomSheetFragment);
                                view = ((Fragment) immersiveProfileBottomSheetFragment).mView;
                                if (view != null) {
                                    r2.A0R(i0l, "ImmersiveProfileSeeMoreFragment", view.getId());
                                    r2.A0X("ImmersiveProfileSeeMoreFragment");
                                    r2.A06();
                                    return;
                                }
                                return;
                            }
                            csz.A0x("user");
                        }
                    }
                }
            } else if (r7 == null) {
                csz.A0x("entryPoint");
            } else {
                r8 = 2bM.A0Q;
                r6 = 2lG.A0W;
                User user4 = immersiveProfileBottomSheetFragment.A06;
                if (user4 == null) {
                    csz.A0x("user");
                } else {
                    jA07 = 7Bs.A07(user4);
                    threadKey = immersiveProfileBottomSheetFragment.A04;
                    if (threadKey == null) {
                        csz.A0x("threadKey");
                    } else {
                        HrL.A03(r6, r7, r8, fbUserSession, threadKey.A16(), jA07);
                        ImmersiveProfileBottomSheetFragment.A05(immersiveProfileBottomSheetFragment, "see_more_details");
                        bundleA06 = 001.A06();
                        bundleA06.putString("entry_point", str);
                        user = immersiveProfileBottomSheetFragment.A06;
                        if (user != null) {
                            bundleA06.putString("userId", user.A18);
                            i0l = new I0L();
                            i0l.setArguments(bundleA06);
                            r2 = HqC.A0E(immersiveProfileBottomSheetFragment);
                            view = ((Fragment) immersiveProfileBottomSheetFragment).mView;
                            if (view != null) {
                                r2.A0R(i0l, "ImmersiveProfileSeeMoreFragment", view.getId());
                                r2.A0X("ImmersiveProfileSeeMoreFragment");
                                r2.A06();
                                return;
                            }
                            return;
                        }
                        csz.A0x("user");
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    @Override // X.InterfaceC0801Kpr
    public void FEK() {
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = this.A00;
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        19I.A0H(immersiveProfileBottomSheetFragment.A08);
        Jw6.A00(2lG.A1V, ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession);
        18w.A00(247476).get();
        0YG r0 = ((Fragment) immersiveProfileBottomSheetFragment).mFragmentManager;
        if (r0 == null) {
            throw 001.A0Q("Required value was null.");
        }
        JqT jqT = new JqT(r0);
        jqT.A00 = new C0085KQm(immersiveProfileBottomSheetFragment);
        0YG r1 = ((Fragment) immersiveProfileBottomSheetFragment).mFragmentManager;
        if (r1 == null) {
            throw 001.A0Q("Required value was null.");
        }
        jqT.A00(r1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0801Kpr
    public void FES() throws 0S4 {
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = this.A00;
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        19I.A0H(immersiveProfileBottomSheetFragment.A08);
        Jw6.A00(2lG.A27, ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession);
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession;
        Context contextRequireContext = immersiveProfileBottomSheetFragment.requireContext();
        0YG r2 = ((Fragment) immersiveProfileBottomSheetFragment).mFragmentManager;
        if (r2 == null) {
            throw 001.A0P();
        }
        MigColorScheme migColorScheme = immersiveProfileBottomSheetFragment.A05;
        if (migColorScheme == null) {
            Fv3.A1B();
            throw 0S4.createAndThrow();
        }
        new PA6(contextRequireContext, r2, fbUserSession, migColorScheme).A00(((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:22:0x007e  */
    @Override // X.InterfaceC0801Kpr
    public void FFe() throws 0S4 {
        boolean z;
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = this.A00;
        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
        19I.A0H(immersiveProfileBottomSheetFragment.A07);
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession;
        8eU r4 = immersiveProfileBottomSheetFragment.A00;
        if (r4 == null) {
            HqA.A12();
        } else {
            2bM r5 = 2bM.A0R;
            2lG r3 = 2lG.A29;
            User user = immersiveProfileBottomSheetFragment.A06;
            if (user == null) {
                csz.A0x("user");
            } else {
                long jA07 = 7Bs.A07(user);
                ThreadKey threadKey = immersiveProfileBottomSheetFragment.A04;
                if (threadKey == null) {
                    HqA.A11();
                } else {
                    HrL.A03(r3, r4, r5, fbUserSession, threadKey.A16(), jA07);
                    ImmersiveProfileBottomSheetFragment.A05(immersiveProfileBottomSheetFragment, "video_call");
                    User user2 = immersiveProfileBottomSheetFragment.A06;
                    if (user2 != null) {
                        ThreadKey threadKeyA0X = ThreadKey.A0X(7Bs.A07(user2), 4HW.A0C(((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession));
                        long j = threadKeyA0X.A02;
                        if (j > 0) {
                            Hro hro = (Hro) 190.A03(114914);
                            if (!1WZ.A00(immersiveProfileBottomSheetFragment.requireContext())) {
                                z = 1yw.A00(immersiveProfileBottomSheetFragment.requireContext());
                            }
                            String strA02 = hro.A02(((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession, threadKeyA0X, z, false);
                            ((7o0) Fv3.A0v(immersiveProfileBottomSheetFragment, 98909)).A0F(immersiveProfileBottomSheetFragment.requireContext(), ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession, new 5QO(threadKeyA0X, (CallSurfaceLoggingParams) null, 18l.A0f(), strA02, (String) null, "profile_in_messenger", (String) null, (String) null, j, true, true, false, false));
                            return;
                        }
                        return;
                    }
                    csz.A0x("user");
                }
            }
        }
        throw 0S4.createAndThrow();
    }
}
