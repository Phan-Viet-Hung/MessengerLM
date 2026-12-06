package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.xapp.messaging.composer.text.event.ClearTextEvent;
import com.facebook.xapp.messaging.composer.text.event.InsertTextEvent;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5816Mw0 implements Hn7 {
    public WeakReference A00;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void EnN(C2409LbW c2409LbW, int i) throws 0S4 {
        csz.A0n(c2409LbW);
        L9j l9j = (L9j) this.A00.get();
        if (l9j != null) {
            C5017MfQ c5017MfQ = (C5017MfQ) 190.A03(100214);
            Context context = l9j.A00;
            if (context == null) {
                AbstractC1600L6t.A1A();
            } else {
                FbUserSession fbUserSession = l9j.A04;
                if (fbUserSession == null) {
                    18k.A1I();
                } else {
                    0YG r0 = 18l.A0E(l9j);
                    MigColorScheme migColorScheme = l9j.A09;
                    if (migColorScheme == null) {
                        Fv3.A1B();
                    } else {
                        Note note = l9j.A0A;
                        if (note == null) {
                            AbstractC1600L6t.A19();
                        } else {
                            GDF gdf = l9j.A0C;
                            if (gdf != null) {
                                C5789MvZ c5789MvZ = new C5789MvZ(context, fbUserSession, note, gdf, c2409LbW, c5017MfQ, i);
                                Gvo gvo = new Gvo();
                                gvo.A01 = r0;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                gvo.A04 = migColorScheme;
                                ImmutableList.Builder builder = ImmutableList.builder();
                                builder.add(new HKH(1i4.A3w, c5017MfQ, context.getString(2132030627), 76));
                                builder.add(new HKH(1i4.A3v, c5017MfQ, context.getString(2132030625), 77));
                                gvo.A05 = 393.A00(builder);
                                gvo.A03 = c5789MvZ;
                                HBn hBn = new HBn(gvo);
                                c5017MfQ.A00 = hBn;
                                hBn.A03();
                                return;
                            }
                            AbstractC1600L6t.A1H();
                        }
                    }
                }
            }
            throw 0S4.createAndThrow();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00de  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:56:0x0102  */
    /* JADX WARN: Code duplicated, block: B:57:0x0106  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    public void F4Y(C2409LbW c2409LbW) throws 0S4 {
        boolean z;
        Note note;
        Note note2;
        String str;
        C4643MXr c4643MXr;
        csz.A0n(c2409LbW);
        L9j l9j = (L9j) this.A00.get();
        if (l9j != null) {
            H8a h8a = l9j.A0H;
            if (h8a == null) {
                csz.A0x("replyComposerController");
            } else {
                4nJ r5 = h8a.A05;
                Note note3 = l9j.A0A;
                if (note3 == null) {
                    csz.A0x("note");
                } else {
                    if (7MZ.A00(note3)) {
                        190.A03(98853);
                        if (l9j.A04 == null) {
                            csz.A0x("fbUserSession");
                        } else {
                            z = 18k.A1Y(1B2.A06(), 72339876478325181L);
                            note = l9j.A0A;
                            if (note == null) {
                                csz.A0x("note");
                            } else {
                                if (7MZ.A00(note)) {
                                    if (z) {
                                        note2 = l9j.A0A;
                                        if (note2 == null) {
                                            csz.A0x("note");
                                        } else {
                                            if (7MZ.A00(note2)) {
                                                190.A03(98853);
                                                if (l9j.A04 == null) {
                                                    csz.A0x("fbUserSession");
                                                } else if (18k.A1Y(1B2.A06(), 72339876478325181L)) {
                                                    190.A03(98853);
                                                    if (l9j.A04 == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else if (18k.A1Y(1B2.A06(), 72339876478456255L)) {
                                                        l9j.A0c.A00((C4643MXr) l9j.A0f.getValue(), c2409LbW);
                                                        return;
                                                    }
                                                }
                                            }
                                            AOF.A03(r5, ClearTextEvent.A00);
                                            if (z) {
                                                str = c2409LbW.A00;
                                            } else {
                                                str = c2409LbW.A02;
                                            }
                                        }
                                    } else {
                                        note2 = l9j.A0A;
                                        if (note2 == null) {
                                            csz.A0x("note");
                                        } else {
                                            if (7MZ.A00(note2)) {
                                                190.A03(98853);
                                                if (l9j.A04 == null) {
                                                    csz.A0x("fbUserSession");
                                                } else if (18k.A1Y(1B2.A06(), 72339876478325181L)) {
                                                    190.A03(98853);
                                                    if (l9j.A04 == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else if (18k.A1Y(1B2.A06(), 72339876478456255L)) {
                                                        l9j.A0c.A00((C4643MXr) l9j.A0f.getValue(), c2409LbW);
                                                        return;
                                                    }
                                                }
                                            }
                                            AOF.A03(r5, ClearTextEvent.A00);
                                            if (z) {
                                                str = c2409LbW.A02;
                                            } else {
                                                str = c2409LbW.A00;
                                            }
                                        }
                                    }
                                    csz.A0n(str);
                                    AOF.A03(r5, new InsertTextEvent(str));
                                    c4643MXr = (C4643MXr) l9j.A0f.getValue();
                                    if (c4643MXr != null) {
                                        c4643MXr.A01 = Boolean.valueOf(001.A1U(c4643MXr.A01));
                                        return;
                                    }
                                    return;
                                }
                                190.A03(98853);
                                if (l9j.A04 == null) {
                                    boolean z2 = 18k.A1Y(1B2.A06(), 72339876478390718L);
                                    if (z || !z2) {
                                        note2 = l9j.A0A;
                                        if (note2 == null) {
                                            csz.A0x("note");
                                        } else {
                                            if (7MZ.A00(note2)) {
                                                190.A03(98853);
                                                if (l9j.A04 == null) {
                                                    csz.A0x("fbUserSession");
                                                } else if (18k.A1Y(1B2.A06(), 72339876478325181L)) {
                                                    190.A03(98853);
                                                    if (l9j.A04 == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else if (18k.A1Y(1B2.A06(), 72339876478456255L)) {
                                                        l9j.A0c.A00((C4643MXr) l9j.A0f.getValue(), c2409LbW);
                                                        return;
                                                    }
                                                }
                                            }
                                            AOF.A03(r5, ClearTextEvent.A00);
                                            if (z) {
                                                str = c2409LbW.A02;
                                            } else {
                                                str = c2409LbW.A00;
                                            }
                                        }
                                    } else {
                                        str = c2409LbW.A00;
                                    }
                                    csz.A0n(str);
                                    AOF.A03(r5, new InsertTextEvent(str));
                                    c4643MXr = (C4643MXr) l9j.A0f.getValue();
                                    if (c4643MXr != null) {
                                        c4643MXr.A01 = Boolean.valueOf(001.A1U(c4643MXr.A01));
                                        return;
                                    }
                                    return;
                                }
                                csz.A0x("fbUserSession");
                            }
                        }
                    } else {
                        note = l9j.A0A;
                        if (note == null) {
                            csz.A0x("note");
                        } else {
                            if (7MZ.A00(note)) {
                                if (z) {
                                    note2 = l9j.A0A;
                                    if (note2 == null) {
                                        csz.A0x("note");
                                    } else {
                                        if (7MZ.A00(note2)) {
                                            190.A03(98853);
                                            if (l9j.A04 == null) {
                                                csz.A0x("fbUserSession");
                                            } else if (18k.A1Y(1B2.A06(), 72339876478325181L)) {
                                                190.A03(98853);
                                                if (l9j.A04 == null) {
                                                    csz.A0x("fbUserSession");
                                                } else if (18k.A1Y(1B2.A06(), 72339876478456255L)) {
                                                    l9j.A0c.A00((C4643MXr) l9j.A0f.getValue(), c2409LbW);
                                                    return;
                                                }
                                            }
                                        }
                                        AOF.A03(r5, ClearTextEvent.A00);
                                        if (z) {
                                            str = c2409LbW.A02;
                                        } else {
                                            str = c2409LbW.A00;
                                        }
                                    }
                                } else {
                                    note2 = l9j.A0A;
                                    if (note2 == null) {
                                        csz.A0x("note");
                                    } else {
                                        if (7MZ.A00(note2)) {
                                            190.A03(98853);
                                            if (l9j.A04 == null) {
                                                csz.A0x("fbUserSession");
                                            } else if (18k.A1Y(1B2.A06(), 72339876478325181L)) {
                                                190.A03(98853);
                                                if (l9j.A04 == null) {
                                                    csz.A0x("fbUserSession");
                                                } else if (18k.A1Y(1B2.A06(), 72339876478456255L)) {
                                                    l9j.A0c.A00((C4643MXr) l9j.A0f.getValue(), c2409LbW);
                                                    return;
                                                }
                                            }
                                        }
                                        AOF.A03(r5, ClearTextEvent.A00);
                                        if (z) {
                                            str = c2409LbW.A02;
                                        } else {
                                            str = c2409LbW.A00;
                                        }
                                    }
                                }
                                csz.A0n(str);
                                AOF.A03(r5, new InsertTextEvent(str));
                                c4643MXr = (C4643MXr) l9j.A0f.getValue();
                                if (c4643MXr != null) {
                                    c4643MXr.A01 = Boolean.valueOf(001.A1U(c4643MXr.A01));
                                    return;
                                }
                                return;
                            }
                            190.A03(98853);
                            if (l9j.A04 == null) {
                                if (18k.A1Y(1B2.A06(), 72339876478390718L)) {
                                }
                                if (z) {
                                    note2 = l9j.A0A;
                                    if (note2 == null) {
                                        csz.A0x("note");
                                    } else {
                                        if (7MZ.A00(note2)) {
                                            190.A03(98853);
                                            if (l9j.A04 == null) {
                                                csz.A0x("fbUserSession");
                                            } else if (18k.A1Y(1B2.A06(), 72339876478325181L)) {
                                                190.A03(98853);
                                                if (l9j.A04 == null) {
                                                    csz.A0x("fbUserSession");
                                                } else if (18k.A1Y(1B2.A06(), 72339876478456255L)) {
                                                    l9j.A0c.A00((C4643MXr) l9j.A0f.getValue(), c2409LbW);
                                                    return;
                                                }
                                            }
                                        }
                                        AOF.A03(r5, ClearTextEvent.A00);
                                        if (z) {
                                            str = c2409LbW.A02;
                                        } else {
                                            str = c2409LbW.A00;
                                        }
                                    }
                                } else {
                                    note2 = l9j.A0A;
                                    if (note2 == null) {
                                        csz.A0x("note");
                                    } else {
                                        if (7MZ.A00(note2)) {
                                            190.A03(98853);
                                            if (l9j.A04 == null) {
                                                csz.A0x("fbUserSession");
                                            } else if (18k.A1Y(1B2.A06(), 72339876478325181L)) {
                                                190.A03(98853);
                                                if (l9j.A04 == null) {
                                                    csz.A0x("fbUserSession");
                                                } else if (18k.A1Y(1B2.A06(), 72339876478456255L)) {
                                                    l9j.A0c.A00((C4643MXr) l9j.A0f.getValue(), c2409LbW);
                                                    return;
                                                }
                                            }
                                        }
                                        AOF.A03(r5, ClearTextEvent.A00);
                                        if (z) {
                                            str = c2409LbW.A02;
                                        } else {
                                            str = c2409LbW.A00;
                                        }
                                    }
                                }
                                csz.A0n(str);
                                AOF.A03(r5, new InsertTextEvent(str));
                                c4643MXr = (C4643MXr) l9j.A0f.getValue();
                                if (c4643MXr != null) {
                                    c4643MXr.A01 = Boolean.valueOf(001.A1U(c4643MXr.A01));
                                    return;
                                }
                                return;
                            }
                            csz.A0x("fbUserSession");
                        }
                    }
                }
            }
            throw 0S4.createAndThrow();
        }
    }
}
