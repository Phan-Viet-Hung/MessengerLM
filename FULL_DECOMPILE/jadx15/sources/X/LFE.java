package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSUnitHeader;
import com.facebook.litho.LithoView;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFE extends 38y {
    public static final String __redex_internal_original_name = "OfflineExperimentListFragment";
    public Rcm A00;
    public LE1 A01;

    public void A1e(Bundle bundle) {
        this.A00 = (Rcm) 190.A03(166377);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-2004537798);
        View viewInflate = layoutInflater.inflate(2132804668, viewGroup, false);
        Context context = viewInflate.getContext();
        Rcm rcm = this.A00;
        rcm.getClass();
        ArrayList arrayListA00 = rcm.A00();
        Collections.sort(arrayListA00, new NCH(this, 1));
        LE1 le1 = new LE1();
        le1.A01 = 001.A0z();
        le1.A00 = context;
        this.A01 = le1;
        le1.A01 = arrayListA00;
        le1.A07();
        RecyclerView recyclerViewRequireViewById = viewInflate.requireViewById(2131430703);
        recyclerViewRequireViewById.A1A(this.A01);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.A0s();
        recyclerViewRequireViewById.A1H(linearLayoutManager);
        LithoView lithoViewRequireViewById = viewInflate.requireViewById(2131430702);
        String string = context.getString(2132033483);
        Integer num = 0Rv.A00;
        lithoViewRequireViewById.A11(new FDSUnitHeader(CallerContext.A08, null, null, C5078Mgb.A00(string, null, num), num, num, num, false));
        05s.A08(67785389, iA02);
        return viewInflate;
    }
}
