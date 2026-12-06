package com.facebook.presence.note.presentation;

import X.04M;
import X.18k;
import X.197;
import X.19A;
import X.1HI;
import X.4HW;
import X.5Bx;
import X.C2378Lb1;
import X.C2408LbV;
import X.Dhg;
import X.NGZ;
import X.csz;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.presentation.fetch.NoteEasterEggCreationTriggerFetcher;
import java.util.List;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NoteEasterEggManager {
    public FbUserSession A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public List A04;
    public Set A05;
    public boolean A06;

    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b A[Catch: all -> 0x0051, TRY_ENTER, TryCatch #0 {all -> 0x0051, blocks: (B:25:0x004b, B:26:0x004e), top: B:33:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x004e A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:25:0x004b, B:26:0x004e), top: B:33:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0032 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0011 A[SYNTHETIC] */
    public static final boolean A00(NoteEasterEggManager noteEasterEggManager, C2408LbV c2408LbV, String str, String str2, boolean z) {
        19A r1;
        Object obj;
        csz.A0q(c2408LbV, 0);
        List<C2378Lb1> list = c2408LbV.A02;
        if (!list.isEmpty()) {
            for (C2378Lb1 c2378Lb1 : list) {
                boolean z2 = c2378Lb1.A01;
                String str3 = c2378Lb1.A00;
                if (z2) {
                    if (str3 != null) {
                        r1 = new 19A(str3, 197.A03);
                        try {
                            if (r1.A09(str)) {
                                if (!z) {
                                    obj = noteEasterEggManager.A02;
                                    synchronized (obj) {
                                        noteEasterEggManager.A06 = false;
                                    }
                                }
                            } else if (r1.A09(str2)) {
                                if (!z) {
                                    obj = noteEasterEggManager.A02;
                                    synchronized (obj) {
                                        noteEasterEggManager.A06 = true;
                                    }
                                }
                            }
                            return true;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    continue;
                } else {
                    if (str3 != null) {
                        r1 = Dhg.A0x(str3);
                        if (r1.A09(str)) {
                            if (!z) {
                                obj = noteEasterEggManager.A02;
                                synchronized (obj) {
                                    noteEasterEggManager.A06 = false;
                                }
                            }
                        } else if (r1.A09(str2)) {
                            if (!z) {
                                obj = noteEasterEggManager.A02;
                                synchronized (obj) {
                                    noteEasterEggManager.A06 = true;
                                }
                            }
                        }
                        return true;
                    }
                    continue;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public final Object A01(5Bx r7) {
        boolean z;
        NGZ ngz;
        Unit unit;
        if (r7 instanceof NGZ) {
            z = ((NGZ) r7).$t == 2;
        }
        if (z) {
            ngz = (NGZ) r7;
            int i = ngz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                ngz.A00 = i - Integer.MIN_VALUE;
            } else {
                ngz = new NGZ(this, r7, 2);
            }
        } else {
            ngz = new NGZ(this, r7, 2);
        }
        Object objA00 = ngz.A03;
        1HI r3 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            NoteEasterEggCreationTriggerFetcher noteEasterEggCreationTriggerFetcher = (NoteEasterEggCreationTriggerFetcher) 4HW.A0u(this.A00, 1, 131451);
            NGZ.A01(ngz, 1);
            objA00 = noteEasterEggCreationTriggerFetcher.A00(ngz);
            if (objA00 == r3) {
                return r3;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA00);
        }
        List list = (List) objA00;
        synchronized (this.A03) {
            this.A04 = list;
            unit = Unit.INSTANCE;
        }
        return unit;
    }
}
