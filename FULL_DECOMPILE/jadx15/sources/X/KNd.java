package X;

import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.data.viewdata.threadsettings.groupmembers.GroupMembersViewData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNd implements 5fh {
    public final int $t;
    public final Object A00;

    public KNd(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final void ETK() throws 0S4 {
        String strValueOf;
        Integer num;
        switch (this.$t) {
            case 0:
                I0l i0l = (I0l) this.A00;
                int i = I0l.A0h;
                KBP kbp = i0l.A04;
                if (kbp == null) {
                    csz.A0x("viewDataModel");
                } else {
                    kbp.A0v = true;
                    I0l.A0C(i0l);
                    KBP kbp2 = i0l.A04;
                    if (kbp2 == null) {
                        csz.A0x("viewDataModel");
                    } else {
                        int i2 = kbp2.A01;
                        if (i2 == 2) {
                            strValueOf = String.valueOf(kbp2.A02);
                            num = 0Rv.A0u;
                        } else {
                            strValueOf = kbp2.A0b;
                            if (strValueOf == null) {
                                return;
                            }
                            if (i2 == 1) {
                                Integer num2 = kbp2.A0V;
                                num = 0Rv.A0j;
                                if (num2 != num) {
                                    num = 0Rv.A0Y;
                                }
                            } else {
                                num = kbp2.A0V == 0Rv.A0j ? 0Rv.A0N : 0Rv.A00;
                            }
                        }
                        ((Fragment) i0l).mFragmentManager.A1P(new KBL(i0l, 9), i0l.getViewLifecycleOwner(), "realtime_request_key");
                        5KX r4 = i0l.A01;
                        if (r4 == null) {
                            return;
                        }
                        KBP kbp3 = i0l.A04;
                        if (kbp3 == null) {
                            csz.A0x("viewDataModel");
                        } else {
                            ThreadKey threadKey = kbp3.A0O;
                            String strA06 = kbp3.A06();
                            KBP kbp4 = i0l.A04;
                            if (kbp4 == null) {
                                csz.A0x("viewDataModel");
                            } else {
                                ArrayList arrayListA11 = 001.A11(kbp4.A0n.values());
                                KBP kbp5 = i0l.A04;
                                if (kbp5 == null) {
                                    csz.A0x("viewDataModel");
                                } else {
                                    ArrayList arrayListA12 = 001.A11(kbp5.A0m.values());
                                    KBP kbp6 = i0l.A04;
                                    if (kbp6 != null) {
                                        I0z.A02(r4, kbp6.A0J, threadKey, num, strValueOf, strA06, arrayListA11, arrayListA12, kbp6.A0q);
                                        return;
                                    }
                                    csz.A0x("viewDataModel");
                                }
                            }
                        }
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                I1K i1k = (I1K) this.A00;
                i1k.A0I = true;
                I1K.A04(i1k);
                5KX r3 = 2C2.A00(i1k.A05);
                I1K.A02(i1k);
                if (i1k.A02 == null) {
                    18k.A1I();
                } else {
                    i1k.requireContext();
                    GroupMembersViewData groupMembersViewData = i1k.A08;
                    if (groupMembersViewData == null) {
                        csz.A0x("groupMembersViewData");
                    } else {
                        ThreadKey threadKeyA04 = groupMembersViewData.A04();
                        GroupMembersViewData groupMembersViewData2 = i1k.A08;
                        if (groupMembersViewData2 != null) {
                            ThreadSummary threadSummaryA05 = groupMembersViewData2.A05();
                            190.A03(115226);
                            if (threadSummaryA05.A0c == null) {
                                throw 001.A0P();
                            }
                            I0z.A02(r3, (CommunityMessagingFbGroupType) null, threadKeyA04, 0Rv.A0C, HqA.A0l(threadSummaryA05), "sessionId", 001.A0z(), 001.A0z(), false);
                            return;
                        }
                        csz.A0x("groupMembersViewData");
                    }
                }
                break;
            default:
                d6i d6iVar = ((d78) this.A00).A05;
                csz.A0p(d6iVar);
                d6iVar.A0E();
                return;
        }
        throw 0S4.createAndThrow();
    }
}
