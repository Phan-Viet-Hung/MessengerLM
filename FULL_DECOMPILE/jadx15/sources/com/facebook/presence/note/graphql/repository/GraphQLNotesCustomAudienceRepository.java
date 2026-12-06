package com.facebook.presence.note.graphql.repository;

import X.04M;
import X.0J1;
import X.0MK;
import X.18k;
import X.1HI;
import X.1MO;
import X.1MP;
import X.23E;
import X.2DB;
import X.5Bx;
import X.7Ej;
import X.7Ek;
import X.InterfaceC6728NSw;
import X.JUx;
import X.KeJ;
import X.csz;
import X.iCI;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.graphql.customaudience.GraphQLNotesCustomAudienceFetcher;
import com.facebook.presence.note.graphql.customaudience.GraphQLNotesCustomAudienceMutator;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class GraphQLNotesCustomAudienceRepository implements InterfaceC6728NSw {
    public long A00;
    public FbUserSession A01;
    public 0MK A02;
    public 0MK A03;
    public 0MK A04;
    public 0MK A05;
    public 23E A06;

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    @Override // X.InterfaceC6728NSw
    public Object Aow(NotesAudienceListType notesAudienceListType, 5Bx r14) {
        boolean z;
        KeJ keJ;
        7Ek r1;
        List list;
        if (r14 instanceof KeJ) {
            z = ((KeJ) r14).$t == 18;
        }
        if (z) {
            keJ = (KeJ) r14;
            int i = keJ.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                keJ.A00 = i - Integer.MIN_VALUE;
            } else {
                keJ = new KeJ(this, r14, 18);
            }
        } else {
            keJ = new KeJ(this, r14, 18);
        }
        Object objA00 = keJ.A03;
        1HI r8 = 1HI.A02;
        int i2 = keJ.A00;
        try {
            if (i2 == 0) {
                04M.A01(objA00);
                JUx jUx = (JUx) 18k.A0n(this.A02);
                long j = this.A00;
                csz.A0q(notesAudienceListType, 0);
                ReentrantReadWriteLock.ReadLock lock = jUx.A05.readLock();
                lock.lock();
                try {
                    if (1MP.A04(1MP.A07(1MO.A03(((0J1) 18k.A0n(jUx.A02)).now()), jUx.A00), j) <= 0) {
                        int iOrdinal = notesAudienceListType.ordinal();
                        if (iOrdinal == 0) {
                            r1 = new 7Ek(jUx.A03);
                        } else {
                            if (iOrdinal != 1) {
                                throw 18k.A1A();
                            }
                            r1 = new 7Ek(jUx.A04);
                        }
                    } else {
                        r1 = 7Ej.A00;
                    }
                    lock.unlock();
                    if (r1 instanceof 7Ek) {
                        return r1.A00;
                    }
                    GraphQLNotesCustomAudienceFetcher graphQLNotesCustomAudienceFetcher = (GraphQLNotesCustomAudienceFetcher) 18k.A0n(this.A03);
                    keJ.A01 = notesAudienceListType;
                    keJ.A02 = null;
                    keJ.A00 = 1;
                    objA00 = graphQLNotesCustomAudienceFetcher.A00(keJ);
                    if (objA00 == r8) {
                        return r8;
                    }
                } catch (Throwable th) {
                    lock.unlock();
                    throw th;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                notesAudienceListType = (NotesAudienceListType) keJ.A01;
                04M.A01(objA00);
            }
            iCI ici = (iCI) objA00;
            if (ici != null) {
                ((JUx) 18k.A0n(this.A02)).A00(ici);
            }
            JUx jUx2 = (JUx) 18k.A0n(this.A02);
            csz.A0q(notesAudienceListType, 0);
            ReentrantReadWriteLock.ReadLock lock2 = jUx2.A05.readLock();
            lock2.lock();
            try {
                int iOrdinal2 = notesAudienceListType.ordinal();
                if (iOrdinal2 == 0) {
                    list = jUx2.A03;
                } else {
                    if (iOrdinal2 != 1) {
                        throw 18k.A1A();
                    }
                    list = jUx2.A04;
                }
                lock2.unlock();
                return list;
            } catch (Throwable th2) {
                lock2.unlock();
                throw th2;
            }
        } catch (Exception e) {
            ((2DB) 18k.A0n(this.A05)).A02("GraphQLNotesCustomAudienceRepository", "Failed to fetch custom audience", e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    @Override // X.InterfaceC6728NSw
    public Object G34(NotesAudienceListType notesAudienceListType, ImmutableList immutableList, 5Bx r11) {
        boolean z;
        KeJ keJ;
        if (r11 instanceof KeJ) {
            z = ((KeJ) r11).$t == 19;
        }
        if (z) {
            keJ = (KeJ) r11;
            int i = keJ.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                keJ.A00 = i - Integer.MIN_VALUE;
            } else {
                keJ = new KeJ(this, r11, 19);
            }
        } else {
            keJ = new KeJ(this, r11, 19);
        }
        Object objA00 = keJ.A03;
        1HI r6 = 1HI.A02;
        int i2 = keJ.A00;
        boolean z2 = true;
        boolean z3 = false;
        try {
            if (i2 == 0) {
                04M.A01(objA00);
                GraphQLNotesCustomAudienceMutator graphQLNotesCustomAudienceMutator = (GraphQLNotesCustomAudienceMutator) 18k.A0n(this.A04);
                keJ.A01 = null;
                keJ.A02 = null;
                keJ.A00 = 1;
                objA00 = graphQLNotesCustomAudienceMutator.A00(notesAudienceListType, immutableList, keJ);
                if (objA00 == r6) {
                    return r6;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(objA00);
            }
            iCI ici = (iCI) objA00;
            if (ici != null) {
                ((JUx) 18k.A0n(this.A02)).A00(ici);
            } else {
                ((2DB) 18k.A0n(this.A05)).A04("GraphQLNotesCustomAudienceRepository", "Failed to update custom audience", new Object[0]);
                z2 = false;
            }
            z3 = z2;
        } catch (Exception unused) {
            ((2DB) 18k.A0n(this.A05)).A04("GraphQLNotesCustomAudienceRepository", "Failed to update custom audience", new Object[0]);
        }
        return Boolean.valueOf(z3);
    }
}
