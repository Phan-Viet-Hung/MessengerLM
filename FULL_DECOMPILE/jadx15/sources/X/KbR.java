package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.concurrent.ExecutionException;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbR implements Runnable {
    public static final String __redex_internal_original_name = "OmnipickerInviteToChannelFragment$afterOnViewCreated$1$1";
    public final /* synthetic */ I0l A00;
    public final /* synthetic */ ThreadSummary A01;
    public final /* synthetic */ ListenableFuture A02;

    public KbR(I0l i0l, ThreadSummary threadSummary, ListenableFuture listenableFuture) {
        this.A02 = listenableFuture;
        this.A00 = i0l;
        this.A01 = threadSummary;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:110:0x0232  */
    /* JADX WARN: Code duplicated, block: B:112:0x0236  */
    /* JADX WARN: Code duplicated, block: B:114:0x0249  */
    /* JADX WARN: Code duplicated, block: B:115:0x024c  */
    /* JADX WARN: Code duplicated, block: B:116:0x024f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0258  */
    /* JADX WARN: Code duplicated, block: B:124:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:127:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:129:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:135:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:138:0x0303  */
    /* JADX WARN: Code duplicated, block: B:139:0x0308  */
    /* JADX WARN: Code duplicated, block: B:141:0x030c  */
    /* JADX WARN: Code duplicated, block: B:143:0x0310  */
    /* JADX WARN: Code duplicated, block: B:146:0x0320  */
    /* JADX WARN: Code duplicated, block: B:147:0x0325  */
    /* JADX WARN: Code duplicated, block: B:148:0x0328  */
    /* JADX WARN: Code duplicated, block: B:150:0x0330  */
    /* JADX WARN: Code duplicated, block: B:151:0x0335  */
    /* JADX WARN: Code duplicated, block: B:153:0x0339  */
    /* JADX WARN: Code duplicated, block: B:156:0x035f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0364  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:68:0x0151  */
    /* JADX WARN: Code duplicated, block: B:69:0x0156  */
    /* JADX WARN: Code duplicated, block: B:71:0x015a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0163  */
    /* JADX WARN: Code duplicated, block: B:75:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x0187  */
    /* JADX WARN: Code duplicated, block: B:82:0x0199  */
    /* JADX WARN: Code duplicated, block: B:84:0x019d  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:93:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:96:0x01de  */
    /* JADX WARN: Instruction removed from duplicated block: B:116:0x024f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:124:0x02b8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x00cd, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        String str;
        long jA04;
        KBP kbp;
        String strA06;
        boolean z;
        Jgh jgh;
        boolean zA05;
        long jA12;
        ThreadKey threadKey;
        FbUserSession fbUserSession;
        J0n j0n;
        boolean z2;
        String str2;
        long jLongValue;
        boolean z3;
        String str3;
        long j;
        long jA02;
        Context context;
        Hvj hvj;
        Hvj hvj2;
        Hvj hvj3;
        KBP kbp2;
        Long lA0q;
        K5e k5e;
        KBP kbp3;
        String strA07;
        KBP kbp4;
        ThreadKey threadKey2;
        Long lA1S;
        ThreadKey threadKey3;
        CommunityMemberListSource communityMemberListSource;
        try {
            Object obj = this.A02.get();
            csz.A0a(obj);
            jA04 = 001.A04(obj);
        } catch (InterruptedException e) {
            e = e;
            str = "InterruptedException while fetching community size.";
            0sS.A0N("OmnipickerInviteToChannelFragment_invite", e, str);
            jA04 = 0;
        } catch (ExecutionException e2) {
            e = e2;
            str = "ExecutionException while fetching community size.";
            0sS.A0N("OmnipickerInviteToChannelFragment_invite", e, str);
            jA04 = 0;
        }
        I0l i0l = this.A00;
        ThreadSummary threadSummary = this.A01;
        int i = I0l.A0h;
        KBP kbp5 = i0l.A04;
        if (kbp5 == null) {
            csz.A0x("viewDataModel");
        } else {
            kbp5.A03 = jA04;
            kbp5.A0A(threadSummary);
            KBP kbp6 = i0l.A04;
            if (kbp6 == null) {
                csz.A0x("viewDataModel");
            } else {
                if (kbp6.A01 == 2 && kbp6.A0V == 0Rv.A00 && i0l.getContext() != null) {
                    Context context2 = i0l.getContext();
                    if (context2 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    i0l.A0D = 18l.A0i(context2.getResources(), 2132021231);
                }
                KBP kbp7 = i0l.A04;
                if (kbp7 == null) {
                    csz.A0x("viewDataModel");
                } else {
                    int i2 = kbp7.A01;
                    Integer num = 0Rv.A00;
                    if (i2 != 0 || kbp7.A0V != num) {
                        if (kbp7.A01 == 1 && jA04 > 10 && kbp7.A0V == num) {
                            i0l.A0D = 18l.A0i(7Bs.A0A(i0l), 2132021230);
                        }
                        kbp = i0l.A04;
                        if (kbp == null) {
                            csz.A0x("viewDataModel");
                        } else {
                            strA06 = I0l.A06(i0l);
                            if (strA06 != null) {
                                z = strA06.length() == 0;
                            }
                            jgh = i0l.A0S;
                            csz.A0f(jgh);
                            zA05 = 2mY.A05(threadSummary);
                            kbp.A0A(threadSummary);
                            19I.A0H(kbp.A0B);
                            long j2 = kbp.A02;
                            if (zA05) {
                                threadKey3 = threadSummary.A0e;
                                if (threadKey3 == null) {
                                    throw 001.A0Q("Required value was null.");
                                }
                                jA12 = threadKey3.A04;
                            } else if (kbp.A01 != 1 || (threadKey = kbp.A0O) == null) {
                                jA12 = 0;
                            } else {
                                jA12 = threadKey.A12();
                            }
                            fbUserSession = kbp.A07;
                            csz.A0f(fbUserSession);
                            J0n j0n2 = new J0n((2Ec) 195.A02(98856), Long.valueOf(j2));
                            j0n2.A00 = j2;
                            j0n2.A01 = jA12;
                            j0n2.A02 = fbUserSession;
                            j0n2.A03 = new Hqp(j0n2, 7);
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            kbp.A0L = j0n2;
                            30y r2 = (30y) 4HW.A0u(fbUserSession, 1, 65579);
                            long j3 = j0n2.A00;
                            long j4 = j0n2.A01;
                            5He r3 = 18k.A0a(r2, 0);
                            MailboxFutureImpl mailboxFutureImplA03 = 390.A03(r3);
                            18m.A15(mailboxFutureImplA03, r3, new KUN(r2, mailboxFutureImplA03, 6, j3, j4), false);
                            j0n = kbp.A0L;
                            if (j0n == null) {
                                csz.A0x("directInvitePresetResource");
                            } else {
                                LifecycleOwner lifecycleOwner = kbp.A05;
                                KBh.A01(lifecycleOwner, j0n, jgh, kbp, 13);
                                java.util.Map map = kbp.A0k;
                                z2 = true;
                                18k.A1R("COPY_LINK", !csz.areEqual(map.get("COPY_LINK"), false), map);
                                str2 = kbp.A0b;
                                if (str2 != null || (lA1S = Skh.A1S(str2)) == null) {
                                    jLongValue = 0;
                                } else {
                                    jLongValue = lA1S.longValue();
                                }
                                if (HqB.A1Y(kbp.A02, jLongValue) || kbp.A01 != 1) {
                                    z3 = kbp.A0D();
                                }
                                kbp.A0q = z3;
                                if (kbp.A0V != num) {
                                    z2 = false;
                                } else if (!HqB.A1Y(kbp.A02, threadSummary.A08) && !threadSummary.A0e.A1X()) {
                                    z2 = false;
                                }
                                kbp.A0s = z2;
                                kbp.A09(jgh);
                                if (zA05) {
                                    19I.A0H(kbp.A0E);
                                    context = kbp.A04;
                                    jA02 = kbp.A02;
                                } else {
                                    str3 = kbp.A0b;
                                    if (str3 != null) {
                                        j = Long.parseLong(str3);
                                    } else {
                                        j = 0;
                                    }
                                    jA02 = HqB.A02(kbp.A02, j);
                                    19I.A0H(kbp.A0E);
                                    context = kbp.A04;
                                }
                                Hvj hvjA00 = Jwo.A00(context, fbUserSession, jA02);
                                kbp.A0N = hvjA00;
                                hvjA00.observe(lifecycleOwner, new KBU(1, jgh, kbp, z));
                                if (18m.A1a(kbp.A0p) || !K5C.A02(kbp.A0b)) {
                                    kbp.A0T = ImmutableList.of();
                                    hvj = kbp.A0N;
                                    if (hvj == null) {
                                        csz.A0x("memberListResource");
                                    } else {
                                        hvj.A03(new Iqb(kbp.A01 != 1 ? kbp.A0O : null, Collections.singletonList(JEv.A03), QJa.A00), kbp.A0V, kbp.A0X, kbp.A00, true);
                                        hvj2 = kbp.A0N;
                                        if (hvj2 == null) {
                                            csz.A0x("memberListResource");
                                        } else {
                                            hvj2.A01();
                                            hvj3 = kbp.A0N;
                                            if (hvj3 != null) {
                                                hvj3.A02();
                                            }
                                            kbp2 = i0l.A04;
                                            if (kbp2 == null) {
                                                csz.A0x("viewDataModel");
                                            } else {
                                                if (kbp2.A01 == 0) {
                                                    threadKey2 = kbp2.A0O;
                                                    if (threadKey2 != null) {
                                                        throw 001.A0Q("Required value was null.");
                                                    }
                                                    lA0q = 4HW.A0q(threadKey2);
                                                } else {
                                                    lA0q = null;
                                                }
                                                k5e = (K5e) 19I.A0F(i0l.A0L);
                                                kbp3 = i0l.A04;
                                                if (kbp3 == null) {
                                                    csz.A0x("viewDataModel");
                                                } else {
                                                    strA07 = kbp3.A06();
                                                    kbp4 = i0l.A04;
                                                    if (kbp4 == null) {
                                                        String str4 = kbp4.A0b;
                                                        Long lA0Z = str4 != null ? 18l.A0Z(str4) : null;
                                                        Integer num2 = kbp4.A0V;
                                                        String str5 = kbp4.A0f;
                                                        boolean zA0q = 002.A0q(kbp4.A01, 1);
                                                        csz.A0g(num2);
                                                        k5e.A05 = strA07;
                                                        k5e.A02 = lA0Z;
                                                        k5e.A03 = lA0q;
                                                        k5e.A06 = zA0q;
                                                        k5e.A00 = K5e.A00(k5e, num2);
                                                        k5e.A01 = num2;
                                                        k5e.A04 = str5;
                                                        return;
                                                    }
                                                    csz.A0x("viewDataModel");
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (kbp.A0O != null) {
                                        19I.A0H(kbp.A0D);
                                        long j5 = kbp.A02;
                                        ThreadKey threadKey4 = kbp.A0O;
                                        long jA13 = threadKey4 != null ? threadKey4.A12() : 0L;
                                        Integer num3 = kbp.A0U;
                                        csz.A0f(num3);
                                        Hvf hvf = new Hvf();
                                        hvf.A00 = j5;
                                        hvf.A01 = jA13;
                                        hvf.A05 = num3;
                                        hvf.A02 = fbUserSession;
                                        hvf.A03 = 19H.A00(98856);
                                        hvf.A04 = new Hqp(hvf, 12);
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        kbp.A0M = hvf;
                                    }
                                    if (kbp.A0V != 0Rv.A0u) {
                                        kbp.A0t = false;
                                    }
                                    Hvf hvf2 = kbp.A0M;
                                    if (hvf2 == null) {
                                        csz.A0x("groupThreadResource");
                                    } else {
                                        KBh.A01(lifecycleOwner, hvf2, jgh, kbp, 14);
                                        Hvf hvf3 = kbp.A0M;
                                        if (hvf3 == null) {
                                            csz.A0x("groupThreadResource");
                                        } else {
                                            30y r9 = (30y) 1DJ.A06(hvf3.A02, 65579);
                                            5He r4 = 18k.A0a(r9, 0);
                                            MailboxFutureImpl mailboxFutureImplA04 = 390.A03(r4);
                                            18m.A15(mailboxFutureImplA04, r4, new HqT(r9, mailboxFutureImplA04, 11), false);
                                            MailboxFeature mailboxFeature = (MailboxFeature) 1DJ.A06(hvf3.A02, 65579);
                                            long j6 = hvf3.A00;
                                            long j7 = hvf3.A01;
                                            int iA00 = JYB.A00(hvf3.A05);
                                            5He r11 = 18k.A0a(mailboxFeature, 0);
                                            MailboxFutureImpl mailboxFutureImplA05 = 390.A03(r11);
                                            MailboxFutureImpl mailboxFutureImplA06 = 390.A03(r11);
                                            Fv8.A1P(mailboxFutureImplA05, mailboxFutureImplA06, r11, new C0142KSs(iA00, 1, j6, j7, mailboxFeature, mailboxFutureImplA06, mailboxFutureImplA05));
                                            kbp.A0T = ImmutableList.of();
                                            hvj = kbp.A0N;
                                            if (hvj == null) {
                                                csz.A0x("memberListResource");
                                            } else {
                                                hvj.A03(new Iqb(kbp.A01 != 1 ? kbp.A0O : null, Collections.singletonList(JEv.A03), QJa.A00), kbp.A0V, kbp.A0X, kbp.A00, true);
                                                hvj2 = kbp.A0N;
                                                if (hvj2 == null) {
                                                    csz.A0x("memberListResource");
                                                } else {
                                                    hvj2.A01();
                                                    hvj3 = kbp.A0N;
                                                    if (hvj3 != null) {
                                                        hvj3.A02();
                                                    }
                                                    kbp2 = i0l.A04;
                                                    if (kbp2 == null) {
                                                        csz.A0x("viewDataModel");
                                                    } else {
                                                        if (kbp2.A01 == 0) {
                                                            threadKey2 = kbp2.A0O;
                                                            if (threadKey2 != null) {
                                                                throw 001.A0Q("Required value was null.");
                                                            }
                                                            lA0q = 4HW.A0q(threadKey2);
                                                        } else {
                                                            lA0q = null;
                                                        }
                                                        k5e = (K5e) 19I.A0F(i0l.A0L);
                                                        kbp3 = i0l.A04;
                                                        if (kbp3 == null) {
                                                            csz.A0x("viewDataModel");
                                                        } else {
                                                            strA07 = kbp3.A06();
                                                            kbp4 = i0l.A04;
                                                            if (kbp4 == null) {
                                                                String str6 = kbp4.A0b;
                                                                if (str6 != null) {
                                                                }
                                                                Integer num4 = kbp4.A0V;
                                                                String str7 = kbp4.A0f;
                                                                boolean zA0q2 = 002.A0q(kbp4.A01, 1);
                                                                csz.A0g(num4);
                                                                k5e.A05 = strA07;
                                                                k5e.A02 = lA0Z;
                                                                k5e.A03 = lA0q;
                                                                k5e.A06 = zA0q2;
                                                                k5e.A00 = K5e.A00(k5e, num4);
                                                                k5e.A01 = num4;
                                                                k5e.A04 = str7;
                                                                return;
                                                            }
                                                            csz.A0x("viewDataModel");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (jA04 <= 10 || kbp7.A0D()) {
                        kbp7 = i0l.A04;
                        if (kbp7 == null) {
                            csz.A0x("viewDataModel");
                        } else {
                            communityMemberListSource = CommunityMemberListSource.A07;
                            kbp7.A00 = communityMemberListSource.value;
                            if (kbp7.A01 == 1) {
                                i0l.A0D = 18l.A0i(7Bs.A0A(i0l), 2132021230);
                            }
                            kbp = i0l.A04;
                            if (kbp == null) {
                                csz.A0x("viewDataModel");
                            } else {
                                strA06 = I0l.A06(i0l);
                                if (strA06 != null) {
                                    if (strA06.length() == 0) {
                                    }
                                }
                                jgh = i0l.A0S;
                                csz.A0f(jgh);
                                zA05 = 2mY.A05(threadSummary);
                                kbp.A0A(threadSummary);
                                19I.A0H(kbp.A0B);
                                long j8 = kbp.A02;
                                if (zA05) {
                                    threadKey3 = threadSummary.A0e;
                                    if (threadKey3 == null) {
                                        throw 001.A0Q("Required value was null.");
                                    }
                                    jA12 = threadKey3.A04;
                                } else if (kbp.A01 != 1) {
                                    jA12 = 0;
                                } else {
                                    jA12 = 0;
                                }
                                fbUserSession = kbp.A07;
                                csz.A0f(fbUserSession);
                                J0n j0n3 = new J0n((2Ec) 195.A02(98856), Long.valueOf(j8));
                                j0n3.A00 = j8;
                                j0n3.A01 = jA12;
                                j0n3.A02 = fbUserSession;
                                j0n3.A03 = new Hqp(j0n3, 7);
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                kbp.A0L = j0n3;
                                30y r5 = (30y) 4HW.A0u(fbUserSession, 1, 65579);
                                long j9 = j0n3.A00;
                                long j10 = j0n3.A01;
                                5He r6 = 18k.A0a(r5, 0);
                                MailboxFutureImpl mailboxFutureImplA07 = 390.A03(r6);
                                18m.A15(mailboxFutureImplA07, r6, new KUN(r5, mailboxFutureImplA07, 6, j9, j10), false);
                                j0n = kbp.A0L;
                                if (j0n == null) {
                                    csz.A0x("directInvitePresetResource");
                                } else {
                                    LifecycleOwner lifecycleOwner2 = kbp.A05;
                                    KBh.A01(lifecycleOwner2, j0n, jgh, kbp, 13);
                                    java.util.Map map2 = kbp.A0k;
                                    z2 = true;
                                    18k.A1R("COPY_LINK", !csz.areEqual(map2.get("COPY_LINK"), false), map2);
                                    str2 = kbp.A0b;
                                    if (str2 != null) {
                                        jLongValue = 0;
                                    } else {
                                        jLongValue = 0;
                                    }
                                    if (HqB.A1Y(kbp.A02, jLongValue)) {
                                        if (kbp.A0D()) {
                                        }
                                    } else {
                                        if (kbp.A0D()) {
                                        }
                                    }
                                    kbp.A0q = z3;
                                    if (kbp.A0V != num) {
                                        z2 = false;
                                    } else if (!HqB.A1Y(kbp.A02, threadSummary.A08)) {
                                        z2 = false;
                                    }
                                    kbp.A0s = z2;
                                    kbp.A09(jgh);
                                    if (zA05) {
                                        19I.A0H(kbp.A0E);
                                        context = kbp.A04;
                                        jA02 = kbp.A02;
                                    } else {
                                        str3 = kbp.A0b;
                                        if (str3 != null) {
                                            j = Long.parseLong(str3);
                                        } else {
                                            j = 0;
                                        }
                                        jA02 = HqB.A02(kbp.A02, j);
                                        19I.A0H(kbp.A0E);
                                        context = kbp.A04;
                                    }
                                    Hvj hvjA01 = Jwo.A00(context, fbUserSession, jA02);
                                    kbp.A0N = hvjA01;
                                    hvjA01.observe(lifecycleOwner2, new KBU(1, jgh, kbp, z));
                                    if (18m.A1a(kbp.A0p)) {
                                        kbp.A0T = ImmutableList.of();
                                        hvj = kbp.A0N;
                                        if (hvj == null) {
                                            csz.A0x("memberListResource");
                                        } else {
                                            hvj.A03(new Iqb(kbp.A01 != 1 ? kbp.A0O : null, Collections.singletonList(JEv.A03), QJa.A00), kbp.A0V, kbp.A0X, kbp.A00, true);
                                            hvj2 = kbp.A0N;
                                            if (hvj2 == null) {
                                                csz.A0x("memberListResource");
                                            } else {
                                                hvj2.A01();
                                                hvj3 = kbp.A0N;
                                                if (hvj3 != null) {
                                                    hvj3.A02();
                                                }
                                                kbp2 = i0l.A04;
                                                if (kbp2 == null) {
                                                    csz.A0x("viewDataModel");
                                                } else {
                                                    if (kbp2.A01 == 0) {
                                                        threadKey2 = kbp2.A0O;
                                                        if (threadKey2 != null) {
                                                            throw 001.A0Q("Required value was null.");
                                                        }
                                                        lA0q = 4HW.A0q(threadKey2);
                                                    } else {
                                                        lA0q = null;
                                                    }
                                                    k5e = (K5e) 19I.A0F(i0l.A0L);
                                                    kbp3 = i0l.A04;
                                                    if (kbp3 == null) {
                                                        csz.A0x("viewDataModel");
                                                    } else {
                                                        strA07 = kbp3.A06();
                                                        kbp4 = i0l.A04;
                                                        if (kbp4 == null) {
                                                            String str8 = kbp4.A0b;
                                                            if (str8 != null) {
                                                            }
                                                            Integer num5 = kbp4.A0V;
                                                            String str9 = kbp4.A0f;
                                                            boolean zA0q3 = 002.A0q(kbp4.A01, 1);
                                                            csz.A0g(num5);
                                                            k5e.A05 = strA07;
                                                            k5e.A02 = lA0Z;
                                                            k5e.A03 = lA0q;
                                                            k5e.A06 = zA0q3;
                                                            k5e.A00 = K5e.A00(k5e, num5);
                                                            k5e.A01 = num5;
                                                            k5e.A04 = str9;
                                                            return;
                                                        }
                                                        csz.A0x("viewDataModel");
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        kbp.A0T = ImmutableList.of();
                                        hvj = kbp.A0N;
                                        if (hvj == null) {
                                            csz.A0x("memberListResource");
                                        } else {
                                            hvj.A03(new Iqb(kbp.A01 != 1 ? kbp.A0O : null, Collections.singletonList(JEv.A03), QJa.A00), kbp.A0V, kbp.A0X, kbp.A00, true);
                                            hvj2 = kbp.A0N;
                                            if (hvj2 == null) {
                                                csz.A0x("memberListResource");
                                            } else {
                                                hvj2.A01();
                                                hvj3 = kbp.A0N;
                                                if (hvj3 != null) {
                                                    hvj3.A02();
                                                }
                                                kbp2 = i0l.A04;
                                                if (kbp2 == null) {
                                                    csz.A0x("viewDataModel");
                                                } else {
                                                    if (kbp2.A01 == 0) {
                                                        threadKey2 = kbp2.A0O;
                                                        if (threadKey2 != null) {
                                                            throw 001.A0Q("Required value was null.");
                                                        }
                                                        lA0q = 4HW.A0q(threadKey2);
                                                    } else {
                                                        lA0q = null;
                                                    }
                                                    k5e = (K5e) 19I.A0F(i0l.A0L);
                                                    kbp3 = i0l.A04;
                                                    if (kbp3 == null) {
                                                        csz.A0x("viewDataModel");
                                                    } else {
                                                        strA07 = kbp3.A06();
                                                        kbp4 = i0l.A04;
                                                        if (kbp4 == null) {
                                                            String str10 = kbp4.A0b;
                                                            if (str10 != null) {
                                                            }
                                                            Integer num6 = kbp4.A0V;
                                                            String str11 = kbp4.A0f;
                                                            boolean zA0q4 = 002.A0q(kbp4.A01, 1);
                                                            csz.A0g(num6);
                                                            k5e.A05 = strA07;
                                                            k5e.A02 = lA0Z;
                                                            k5e.A03 = lA0q;
                                                            k5e.A06 = zA0q4;
                                                            k5e.A00 = K5e.A00(k5e, num6);
                                                            k5e.A01 = num6;
                                                            k5e.A04 = str11;
                                                            return;
                                                        }
                                                        csz.A0x("viewDataModel");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        kbp7 = i0l.A04;
                        if (kbp7 == null) {
                            csz.A0x("viewDataModel");
                        } else {
                            communityMemberListSource = CommunityMemberListSource.A06;
                            kbp7.A00 = communityMemberListSource.value;
                            if (kbp7.A01 == 1) {
                                i0l.A0D = 18l.A0i(7Bs.A0A(i0l), 2132021230);
                            }
                            kbp = i0l.A04;
                            if (kbp == null) {
                                csz.A0x("viewDataModel");
                            } else {
                                strA06 = I0l.A06(i0l);
                                if (strA06 != null) {
                                    if (strA06.length() == 0) {
                                    }
                                }
                                jgh = i0l.A0S;
                                csz.A0f(jgh);
                                zA05 = 2mY.A05(threadSummary);
                                kbp.A0A(threadSummary);
                                19I.A0H(kbp.A0B);
                                long j11 = kbp.A02;
                                if (zA05) {
                                    threadKey3 = threadSummary.A0e;
                                    if (threadKey3 == null) {
                                        throw 001.A0Q("Required value was null.");
                                    }
                                    jA12 = threadKey3.A04;
                                } else if (kbp.A01 != 1) {
                                    jA12 = 0;
                                } else {
                                    jA12 = 0;
                                }
                                fbUserSession = kbp.A07;
                                csz.A0f(fbUserSession);
                                J0n j0n4 = new J0n((2Ec) 195.A02(98856), Long.valueOf(j11));
                                j0n4.A00 = j11;
                                j0n4.A01 = jA12;
                                j0n4.A02 = fbUserSession;
                                j0n4.A03 = new Hqp(j0n4, 7);
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                kbp.A0L = j0n4;
                                30y r7 = (30y) 4HW.A0u(fbUserSession, 1, 65579);
                                long j12 = j0n4.A00;
                                long j13 = j0n4.A01;
                                5He r8 = 18k.A0a(r7, 0);
                                MailboxFutureImpl mailboxFutureImplA08 = 390.A03(r8);
                                18m.A15(mailboxFutureImplA08, r8, new KUN(r7, mailboxFutureImplA08, 6, j12, j13), false);
                                j0n = kbp.A0L;
                                if (j0n == null) {
                                    csz.A0x("directInvitePresetResource");
                                } else {
                                    LifecycleOwner lifecycleOwner3 = kbp.A05;
                                    KBh.A01(lifecycleOwner3, j0n, jgh, kbp, 13);
                                    java.util.Map map3 = kbp.A0k;
                                    z2 = true;
                                    18k.A1R("COPY_LINK", !csz.areEqual(map3.get("COPY_LINK"), false), map3);
                                    str2 = kbp.A0b;
                                    if (str2 != null) {
                                        jLongValue = 0;
                                    } else {
                                        jLongValue = 0;
                                    }
                                    if (HqB.A1Y(kbp.A02, jLongValue)) {
                                        if (kbp.A0D()) {
                                        }
                                    } else {
                                        if (kbp.A0D()) {
                                        }
                                    }
                                    kbp.A0q = z3;
                                    if (kbp.A0V != num) {
                                        z2 = false;
                                    } else if (!HqB.A1Y(kbp.A02, threadSummary.A08)) {
                                        z2 = false;
                                    }
                                    kbp.A0s = z2;
                                    kbp.A09(jgh);
                                    if (zA05) {
                                        19I.A0H(kbp.A0E);
                                        context = kbp.A04;
                                        jA02 = kbp.A02;
                                    } else {
                                        str3 = kbp.A0b;
                                        if (str3 != null) {
                                            j = Long.parseLong(str3);
                                        } else {
                                            j = 0;
                                        }
                                        jA02 = HqB.A02(kbp.A02, j);
                                        19I.A0H(kbp.A0E);
                                        context = kbp.A04;
                                    }
                                    Hvj hvjA02 = Jwo.A00(context, fbUserSession, jA02);
                                    kbp.A0N = hvjA02;
                                    hvjA02.observe(lifecycleOwner3, new KBU(1, jgh, kbp, z));
                                    if (18m.A1a(kbp.A0p)) {
                                        kbp.A0T = ImmutableList.of();
                                        hvj = kbp.A0N;
                                        if (hvj == null) {
                                            csz.A0x("memberListResource");
                                        } else {
                                            hvj.A03(new Iqb(kbp.A01 != 1 ? kbp.A0O : null, Collections.singletonList(JEv.A03), QJa.A00), kbp.A0V, kbp.A0X, kbp.A00, true);
                                            hvj2 = kbp.A0N;
                                            if (hvj2 == null) {
                                                csz.A0x("memberListResource");
                                            } else {
                                                hvj2.A01();
                                                hvj3 = kbp.A0N;
                                                if (hvj3 != null) {
                                                    hvj3.A02();
                                                }
                                                kbp2 = i0l.A04;
                                                if (kbp2 == null) {
                                                    csz.A0x("viewDataModel");
                                                } else {
                                                    if (kbp2.A01 == 0) {
                                                        threadKey2 = kbp2.A0O;
                                                        if (threadKey2 != null) {
                                                            throw 001.A0Q("Required value was null.");
                                                        }
                                                        lA0q = 4HW.A0q(threadKey2);
                                                    } else {
                                                        lA0q = null;
                                                    }
                                                    k5e = (K5e) 19I.A0F(i0l.A0L);
                                                    kbp3 = i0l.A04;
                                                    if (kbp3 == null) {
                                                        csz.A0x("viewDataModel");
                                                    } else {
                                                        strA07 = kbp3.A06();
                                                        kbp4 = i0l.A04;
                                                        if (kbp4 == null) {
                                                            String str12 = kbp4.A0b;
                                                            if (str12 != null) {
                                                            }
                                                            Integer num7 = kbp4.A0V;
                                                            String str13 = kbp4.A0f;
                                                            boolean zA0q5 = 002.A0q(kbp4.A01, 1);
                                                            csz.A0g(num7);
                                                            k5e.A05 = strA07;
                                                            k5e.A02 = lA0Z;
                                                            k5e.A03 = lA0q;
                                                            k5e.A06 = zA0q5;
                                                            k5e.A00 = K5e.A00(k5e, num7);
                                                            k5e.A01 = num7;
                                                            k5e.A04 = str13;
                                                            return;
                                                        }
                                                        csz.A0x("viewDataModel");
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        kbp.A0T = ImmutableList.of();
                                        hvj = kbp.A0N;
                                        if (hvj == null) {
                                            csz.A0x("memberListResource");
                                        } else {
                                            hvj.A03(new Iqb(kbp.A01 != 1 ? kbp.A0O : null, Collections.singletonList(JEv.A03), QJa.A00), kbp.A0V, kbp.A0X, kbp.A00, true);
                                            hvj2 = kbp.A0N;
                                            if (hvj2 == null) {
                                                csz.A0x("memberListResource");
                                            } else {
                                                hvj2.A01();
                                                hvj3 = kbp.A0N;
                                                if (hvj3 != null) {
                                                    hvj3.A02();
                                                }
                                                kbp2 = i0l.A04;
                                                if (kbp2 == null) {
                                                    csz.A0x("viewDataModel");
                                                } else {
                                                    if (kbp2.A01 == 0) {
                                                        threadKey2 = kbp2.A0O;
                                                        if (threadKey2 != null) {
                                                            throw 001.A0Q("Required value was null.");
                                                        }
                                                        lA0q = 4HW.A0q(threadKey2);
                                                    } else {
                                                        lA0q = null;
                                                    }
                                                    k5e = (K5e) 19I.A0F(i0l.A0L);
                                                    kbp3 = i0l.A04;
                                                    if (kbp3 == null) {
                                                        csz.A0x("viewDataModel");
                                                    } else {
                                                        strA07 = kbp3.A06();
                                                        kbp4 = i0l.A04;
                                                        if (kbp4 == null) {
                                                            String str14 = kbp4.A0b;
                                                            if (str14 != null) {
                                                            }
                                                            Integer num8 = kbp4.A0V;
                                                            String str15 = kbp4.A0f;
                                                            boolean zA0q6 = 002.A0q(kbp4.A01, 1);
                                                            csz.A0g(num8);
                                                            k5e.A05 = strA07;
                                                            k5e.A02 = lA0Z;
                                                            k5e.A03 = lA0q;
                                                            k5e.A06 = zA0q6;
                                                            k5e.A00 = K5e.A00(k5e, num8);
                                                            k5e.A01 = num8;
                                                            k5e.A04 = str15;
                                                            return;
                                                        }
                                                        csz.A0x("viewDataModel");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }
}
