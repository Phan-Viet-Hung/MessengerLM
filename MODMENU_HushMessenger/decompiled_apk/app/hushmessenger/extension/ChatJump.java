package app.hushmessenger.extension;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class ChatJump {
    static final int DATELESS_LOOKS = 5;
    static final long DAY = 86400000;
    static final long EARLIEST = 1072915200000L;
    static final String KEY = "chat_jump";
    static final String LIST = "androidx.recyclerview.widget.RecyclerView";
    static final String PAGES = "chat_page_buttons";
    static final long PAGE_MS = 220;
    static final float PAGE_SHARE = 0.85f;
    static final int SEEK_LOOKS = 80;
    static final int STALL_LOOKS = 8;
    static final long TICK_MS = 450;
    static final int WALK_DEPTH = 7;
    static final int WALK_ITEMS = 50;
    static final int WALK_OBJECTS = 1500;
    static Jump running;
    static volatile Chooser chooser = new Chooser() { // from class: app.hushmessenger.extension.ChatJump$$ExternalSyntheticLambda2
        @Override // app.hushmessenger.extension.ChatJump.Chooser
        public final void choose(Context context, ChatJump.Target target) {
            ChatJump.choose(context, target);
        }
    };
    static volatile Picker picker = new Picker() { // from class: app.hushmessenger.extension.ChatJump$$ExternalSyntheticLambda3
        @Override // app.hushmessenger.extension.ChatJump.Picker
        public final void pick(Context context, long j, ChatJump.Target target) {
            ChatJump.pickDay(context, j, target);
        }
    };
    private static final List<WeakReference<View>> chats = new ArrayList();
    private static final Map<View, Arrow> arrows = new IdentityHashMap();

    interface Chooser {
        void choose(Context context, Target target);
    }

    enum Outcome {
        START,
        FOUND,
        NEXT_DAY,
        NOTHING_AFTER,
        NO_DATES,
        CANCELLED,
        LOST;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Outcome[] valuesCustom() {
            Outcome[] outcomeArrValuesCustom = values();
            int length = outcomeArrValuesCustom.length;
            Outcome[] outcomeArr = new Outcome[length];
            System.arraycopy(outcomeArrValuesCustom, 0, outcomeArr, 0, length);
            return outcomeArr;
        }
    }

    interface Picker {
        void pick(Context context, long j, Target target);
    }

    interface Source {
        boolean atEnd();

        boolean atStart();

        int count();

        void newer();

        void older();

        List<Row> rows();

        void scrollTo(Row row);
    }

    interface Target {
        void jump(long j);
    }

    private ChatJump() {
    }

    public static void chatShown(Object obj, View view) throws PackageManager.NameNotFoundException {
        if (view != null) {
            try {
                if (!Settings.enabled(KEY)) {
                    return;
                }
                if (remember(view)) {
                    view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: app.hushmessenger.extension.ChatJump.1
                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewAttachedToWindow(View view2) throws PackageManager.NameNotFoundException {
                            try {
                                ChatJump.watch(view2);
                            } catch (Throwable th) {
                                Settings.hookFailed(ChatJump.KEY, "Can't watch the chat for a jump", th);
                            }
                            ChatJump.showArrow(view2);
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewDetachedFromWindow(View view2) {
                            ChatJump.hideArrow(view2);
                            Jump jump = ChatJump.running;
                            if (jump == null || jump.chat != view2) {
                                return;
                            }
                            jump.lose();
                        }
                    });
                }
                if (view.isAttachedToWindow()) {
                    watch(view);
                    showArrow(view);
                }
            } catch (Throwable th) {
                Settings.hookFailed(KEY, "Can't watch the chat for a jump", th);
            }
        }
    }

    private static boolean remember(View view) {
        Iterator<WeakReference<View>> it = chats.iterator();
        while (it.hasNext()) {
            View view2 = it.next().get();
            if (view2 == null) {
                it.remove();
            } else if (view2 == view) {
                return false;
            }
        }
        chats.add(new WeakReference<>(view));
        return true;
    }

    static void watch(View view) {
        Window window;
        Window.Callback callback;
        Activity activity = activity(view.getContext());
        if (activity == null || (callback = (window = activity.getWindow()).getCallback()) == null || watching(callback) != null) {
            return;
        }
        window.setCallback((Window.Callback) Proxy.newProxyInstance(ChatJump.class.getClassLoader(), new Class[]{Window.Callback.class}, new Watching(window, callback)));
    }

    static Activity activity(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    static void showOverChat(Dialog dialog, Context context) {
        Window window;
        if (activity(context) == null && (window = dialog.getWindow()) != null) {
            window.setType(2038);
        }
        ChatDialogs.dress(dialog);
        dialog.show();
        ChatDialogs.dressButtons(dialog);
    }

    static Watching watching(Object obj) {
        if (obj == null || !Proxy.isProxyClass(obj.getClass())) {
            return null;
        }
        InvocationHandler invocationHandler = Proxy.getInvocationHandler(obj);
        if (invocationHandler instanceof Watching) {
            return (Watching) invocationHandler;
        }
        return null;
    }

    static View titleAt(View view, int i, int i2) {
        if (view.getVisibility() != 0 || !contains(view, i, i2)) {
            return null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View viewTitleAt = titleAt(viewGroup.getChildAt(childCount), i, i2);
                if (viewTitleAt != null) {
                    return viewTitleAt;
                }
            }
        }
        if (isTitle(view)) {
            return view;
        }
        return null;
    }

    static boolean isTitle(View view) {
        if ((view instanceof EditText) || !(view.isClickable() || view.isLongClickable())) {
            return false;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (height <= 0 || width * 4 < height * DATELESS_LOOKS) {
            return false;
        }
        return !TextUtils.isEmpty(description(view));
    }

    private static CharSequence description(View view) {
        CharSequence contentDescription = view.getContentDescription();
        if (!TextUtils.isEmpty(contentDescription)) {
            return contentDescription;
        }
        AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo = view.createAccessibilityNodeInfo();
        try {
            return accessibilityNodeInfoCreateAccessibilityNodeInfo.getContentDescription();
        } finally {
            accessibilityNodeInfoCreateAccessibilityNodeInfo.recycle();
        }
    }

    static View chatFor(View view) {
        for (Object parent = view.getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
            if (isList(parent.getClass())) {
                return null;
            }
        }
        Rect rectScreenRect = screenRect(view);
        Iterator<WeakReference<View>> it = chats.iterator();
        while (it.hasNext()) {
            View view2 = it.next().get();
            if (view2 != null && view2.isShown() && view2.getRootView() == view.getRootView()) {
                Rect rectScreenRect2 = screenRect(view2);
                if (rectScreenRect.centerX() >= rectScreenRect2.left && rectScreenRect.centerX() < rectScreenRect2.right) {
                    if (inside(view, view2)) {
                        if (rectScreenRect.centerY() < rectScreenRect2.top + (rectScreenRect2.height() / 4)) {
                            return view2;
                        }
                    } else if (rectScreenRect.bottom <= rectScreenRect2.top + 1 && rectScreenRect.bottom >= rectScreenRect2.top - rectScreenRect.height()) {
                        return view2;
                    }
                }
            }
        }
        return null;
    }

    private static boolean inside(View view, View view2) {
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean contains(View view, int i, int i2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return i >= iArr[0] && i2 >= iArr[1] && i < iArr[0] + view.getWidth() && i2 < iArr[1] + view.getHeight();
    }

    private static Rect screenRect(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new Rect(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
    }

    static View listIn(View view) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(view);
        View view2 = null;
        while (!arrayDeque.isEmpty()) {
            View view3 = (View) arrayDeque.poll();
            if (view3.isShown()) {
                if (isList(view3.getClass()) && (view2 == null || area(view3) > area(view2))) {
                    view2 = view3;
                }
                if (view3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        arrayDeque.add(viewGroup.getChildAt(i));
                    }
                }
            }
        }
        return view2;
    }

    static long dateAt(View view, int i, int i2) {
        View viewListIn;
        View viewRowAt;
        Arrow arrow = arrows.get(view);
        if ((arrow != null && arrow.holds(i, i2)) || (viewListIn = listIn(view)) == null || !contains(viewListIn, i, i2) || (viewRowAt = rowAt(viewListIn, i, i2)) == null || listens(viewRowAt)) {
            return 0L;
        }
        return times(Collections.singletonList(viewRowAt), System.currentTimeMillis(), new HashMap())[0];
    }

    static View rowAt(View view, int i, int i2) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && contains(childAt, i, i2)) {
                return childAt;
            }
        }
        return null;
    }

    static boolean listens(View view) {
        if (view.isClickable() || view.isLongClickable()) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                if (listens(viewGroup.getChildAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    static boolean isList(Class<?> cls) {
        while (cls != null) {
            if (LIST.equals(cls.getName())) {
                return true;
            }
            cls = cls.getSuperclass();
        }
        return false;
    }

    private static long area(View view) {
        return ((long) view.getWidth()) * ((long) view.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void start(View view, long j) {
        Jump jump = running;
        if (jump != null) {
            jump.stop(Outcome.CANCELLED);
        }
        View viewListIn = listIn(view);
        if (viewListIn == null) {
            Toast.makeText(view.getContext(), new SettingsText(view.getContext()).get("chat_jump_no_list", new Object[0]), 0).show();
            return;
        }
        Jump jump2 = new Jump(view, new Loader(new ListSource(viewListIn), j));
        running = jump2;
        try {
            jump2.start();
        } catch (Error | RuntimeException e) {
            jump2.stop(Outcome.LOST);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void choose(final Context context, final Target target) {
        SettingsText settingsText = new SettingsText(context);
        showOverChat(new AlertDialog.Builder(context, MaterialYouTheme.chatDialogTheme()).setTitle(settingsText.get("chat_jump_title", new Object[0])).setItems(new CharSequence[]{settingsText.get("chat_jump_first", new Object[0]), settingsText.get("chat_jump_date", new Object[0])}, new DialogInterface.OnClickListener() { // from class: app.hushmessenger.extension.ChatJump$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws PackageManager.NameNotFoundException {
                ChatJump.lambda$2(target, context, dialogInterface, i);
            }
        }).create(), context);
    }

    static /* synthetic */ void lambda$2(Target target, Context context, DialogInterface dialogInterface, int i) throws PackageManager.NameNotFoundException {
        try {
            if (i == 0) {
                target.jump(0L);
            } else {
                picker.pick(context, 0L, target);
            }
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't start the jump", th);
        }
    }

    static void pickDay(Context context, long j, final Target target) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        if (j > 0) {
            calendar2.setTimeInMillis(Math.min(j, calendar.getTimeInMillis()));
        }
        DatePickerDialog datePickerDialog = new DatePickerDialog(context, MaterialYouTheme.chatDialogTheme(), new DatePickerDialog.OnDateSetListener() { // from class: app.hushmessenger.extension.ChatJump$$ExternalSyntheticLambda1
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) throws PackageManager.NameNotFoundException {
                ChatJump.lambda$3(target, datePicker, i, i2, i3);
            }
        }, calendar2.get(1), calendar2.get(2), calendar2.get(DATELESS_LOOKS));
        datePickerDialog.getDatePicker().setMaxDate(calendar.getTimeInMillis());
        showOverChat(datePickerDialog, context);
    }

    static /* synthetic */ void lambda$3(Target target, DatePicker datePicker, int i, int i2, int i3) throws PackageManager.NameNotFoundException {
        try {
            target.jump(midnight(i, i2, i3));
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't start the jump", th);
        }
    }

    static long midnight(int i, int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(i, i2, i3);
        return calendar.getTimeInMillis();
    }

    static final class Row {
        final long time;
        final int top;

        Row(int i, long j) {
            this.top = i;
            this.time = j;
        }
    }

    static final class Loader {
        final long day;
        final long dayEnd;
        private int lastCount = Integer.MIN_VALUE;
        private int looks;
        private boolean sawDate;
        boolean seeking;
        private int seeks;
        final Source source;
        private int stalls;

        Loader(Source source, long j) {
            this.source = source;
            this.day = j;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            calendar.add(ChatJump.DATELESS_LOOKS, 1);
            this.dayEnd = calendar.getTimeInMillis();
        }

        int count() {
            if (this.lastCount == Integer.MIN_VALUE) {
                return -1;
            }
            return this.lastCount;
        }

        Outcome tick() {
            this.looks++;
            if (this.seeking) {
                return seek();
            }
            if (this.day > 0) {
                long jOldest = oldest(this.source.rows());
                if (jOldest > 0) {
                    this.sawDate = true;
                    if (jOldest < this.day) {
                        this.seeking = true;
                        return seek();
                    }
                } else if (!this.sawDate && this.looks >= ChatJump.DATELESS_LOOKS) {
                    return Outcome.NO_DATES;
                }
            }
            int iCount = this.source.count();
            if (this.source.atStart()) {
                this.stalls = iCount == this.lastCount ? this.stalls + 1 : 0;
                this.lastCount = iCount;
                if (this.stalls >= ChatJump.STALL_LOOKS) {
                    if (this.day <= 0) {
                        return Outcome.START;
                    }
                    this.seeking = true;
                    return seek();
                }
            } else {
                this.stalls = 0;
                this.lastCount = iCount;
            }
            this.source.older();
            return null;
        }

        private Outcome seek() {
            for (Row row : this.source.rows()) {
                if (row.time >= this.day) {
                    this.source.scrollTo(row);
                    return row.time < this.dayEnd ? Outcome.FOUND : Outcome.NEXT_DAY;
                }
            }
            if (!this.source.atEnd()) {
                int i = this.seeks + 1;
                this.seeks = i;
                if (i <= ChatJump.SEEK_LOOKS) {
                    this.source.newer();
                    return null;
                }
            }
            return Outcome.NOTHING_AFTER;
        }

        private static long oldest(List<Row> list) {
            long j = 0;
            for (Row row : list) {
                if (row.time > 0 && (j == 0 || row.time < j)) {
                    j = row.time;
                }
            }
            return j;
        }
    }

    static final class ListSource implements Source {
        private final Map<Class<?>, Field[]> fields = new HashMap();
        final View list;

        ListSource(View view) {
            this.list = view;
        }

        @Override // app.hushmessenger.extension.ChatJump.Source
        public int count() {
            AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo = this.list.createAccessibilityNodeInfo();
            try {
                AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfoCreateAccessibilityNodeInfo.getCollectionInfo();
                return collectionInfo != null ? collectionInfo.getRowCount() : -1;
            } finally {
                accessibilityNodeInfoCreateAccessibilityNodeInfo.recycle();
            }
        }

        @Override // app.hushmessenger.extension.ChatJump.Source
        public boolean atStart() {
            return !this.list.canScrollVertically(-1);
        }

        @Override // app.hushmessenger.extension.ChatJump.Source
        public boolean atEnd() {
            return !this.list.canScrollVertically(1);
        }

        @Override // app.hushmessenger.extension.ChatJump.Source
        public void older() {
            this.list.scrollBy(0, Math.max(1, this.list.getHeight()) * (-3));
        }

        @Override // app.hushmessenger.extension.ChatJump.Source
        public void newer() {
            this.list.scrollBy(0, Math.max(1, this.list.getHeight() / 2));
        }

        @Override // app.hushmessenger.extension.ChatJump.Source
        public List<Row> rows() {
            ArrayList arrayList = new ArrayList();
            if (this.list instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) this.list;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        arrayList.add(childAt);
                    }
                }
            }
            Collections.sort(arrayList, new Comparator() { // from class: app.hushmessenger.extension.ChatJump$ListSource$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
                }
            });
            long[] jArrTimes = ChatJump.times(arrayList, System.currentTimeMillis(), this.fields);
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                arrayList2.add(new Row(((View) arrayList.get(i2)).getTop(), jArrTimes[i2]));
            }
            return arrayList2;
        }

        @Override // app.hushmessenger.extension.ChatJump.Source
        public void scrollTo(Row row) {
            this.list.scrollBy(0, (row.top - this.list.getPaddingTop()) - ChatJump.covered(this.list));
        }
    }

    static int covered(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = 0;
        int width = iArr[0] + (view.getWidth() / 2);
        int paddingTop = iArr[1] + view.getPaddingTop();
        List<View> listAbove = above(view);
        int i2 = paddingTop;
        while (i < 4) {
            Iterator<View> it = listAbove.iterator();
            int iMax = i2;
            while (it.hasNext()) {
                iMax = Math.max(iMax, bottomOver(it.next(), width, i2, view.getHeight() / 2));
            }
            if (iMax == i2) {
                break;
            }
            i++;
            i2 = iMax;
        }
        return i2 - paddingTop;
    }

    private static List<View> above(View view) {
        ArrayList arrayList = new ArrayList();
        ViewParent parent = view.getParent();
        View view2 = view;
        while (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            int iIndexOfChild = viewGroup.indexOfChild(view2);
            float z = view2.getZ();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (i != iIndexOfChild && (childAt.getZ() > z || (childAt.getZ() == z && i > iIndexOfChild))) {
                    arrayList.add(childAt);
                }
            }
            parent = viewGroup.getParent();
            view2 = viewGroup;
        }
        return arrayList;
    }

    private static int bottomOver(View view, int i, int i2, int i3) {
        if (view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return i2;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        if (i < iArr[0] || i >= iArr[0] + view.getWidth() || i2 < iArr[1] || i2 >= iArr[1] + view.getHeight()) {
            return i2;
        }
        if (view.getHeight() <= i3) {
            return iArr[1] + view.getHeight();
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int iMax = i2;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                iMax = Math.max(iMax, bottomOver(viewGroup.getChildAt(i4), i, i2, i3));
            }
            return iMax;
        }
        return i2;
    }

    static long[] times(List<View> list, long j, Map<Class<?>, Field[]> map) {
        ArrayList arrayList = new ArrayList(list.size());
        HashMap map2 = new HashMap();
        Iterator<View> it = list.iterator();
        while (it.hasNext()) {
            Set<Long> setCandidates = candidates(it.next(), j, map);
            arrayList.add(setCandidates);
            Iterator<Long> it2 = setCandidates.iterator();
            while (it2.hasNext()) {
                map2.merge(it2.next(), 1, new ChatJump$$ExternalSyntheticLambda4());
            }
        }
        long[] jArr = new long[list.size()];
        for (int i = 0; i < list.size(); i++) {
            for (Long l : (Set) arrayList.get(i)) {
                if (list.size() < 4 || ((Integer) map2.get(l)).intValue() * 2 <= list.size()) {
                    if (jArr[i] == 0 || l.longValue() < jArr[i]) {
                        jArr[i] = l.longValue();
                    }
                }
            }
        }
        return jArr;
    }

    static Set<Long> candidates(View view, long j, Map<Class<?>, Field[]> map) {
        long j2 = j + DAY;
        TreeSet treeSet = new TreeSet();
        IdentityHashMap identityHashMap = new IdentityHashMap();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        identityHashMap.put(view, true);
        arrayDeque.add(view);
        int i = 0;
        arrayDeque2.add(0);
        int i2 = -1;
        while (!arrayDeque.isEmpty()) {
            Object objPoll = arrayDeque.poll();
            int iIntValue = ((Integer) arrayDeque2.poll()).intValue();
            if (i2 >= 0 && iIntValue > i2) {
                break;
            }
            ArrayList arrayList = new ArrayList();
            if (objPoll instanceof View) {
                View view2 = (View) objPoll;
                arrayList.add(view2.getTag());
                arrayList.add(view2.getLayoutParams());
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    for (int i3 = i; i3 < viewGroup.getChildCount() && i3 < WALK_ITEMS; i3++) {
                        arrayList.add(viewGroup.getChildAt(i3));
                    }
                }
            }
            if (objPoll instanceof Object[]) {
                Object[] objArr = (Object[]) objPoll;
                for (int i4 = 0; i4 < objArr.length && i4 < WALK_ITEMS; i4++) {
                    arrayList.add(objArr[i4]);
                }
            } else if ((objPoll instanceof Collection) || (objPoll instanceof Map)) {
                items(objPoll instanceof Map ? ((Map) objPoll).values() : (Collection) objPoll, arrayList);
            } else {
                fields(objPoll, map, arrayList);
            }
            for (Object obj : arrayList) {
                if (!(obj instanceof Long)) {
                    if (iIntValue < WALK_DEPTH && walkable(obj, view) && identityHashMap.size() < WALK_OBJECTS && identityHashMap.put(obj, true) == null) {
                        arrayDeque.add(obj);
                        arrayDeque2.add(Integer.valueOf(iIntValue + 1));
                    }
                } else {
                    long jLongValue = ((Long) obj).longValue();
                    if (jLongValue >= EARLIEST && jLongValue <= j2) {
                        treeSet.add(Long.valueOf(jLongValue));
                        i2 = iIntValue;
                    }
                }
            }
            i = 0;
        }
        return treeSet;
    }

    private static void items(Collection<?> collection, List<Object> list) {
        try {
            int i = 0;
            for (Object obj : collection) {
                int i2 = i + 1;
                if (i < WALK_ITEMS) {
                    list.add(obj);
                    i = i2;
                } else {
                    return;
                }
            }
        } catch (RuntimeException e) {
        }
    }

    private static void fields(Object obj, Map<Class<?>, Field[]> map, List<Object> list) {
        for (Class<?> superclass = obj.getClass(); superclass != null && !platform(superclass.getName()); superclass = superclass.getSuperclass()) {
            Field[] fieldArr = map.get(superclass);
            if (fieldArr == null) {
                fieldArr = readable(superclass);
                map.put(superclass, fieldArr);
            }
            for (Field field : fieldArr) {
                try {
                    list.add(field.getType() == Long.TYPE ? Long.valueOf(field.getLong(obj)) : field.get(obj));
                } catch (IllegalAccessException e) {
                } catch (RuntimeException e2) {
                }
            }
        }
    }

    private static Field[] readable(Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        try {
            for (Field field : cls.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    Class<?> type = field.getType();
                    if (!type.isPrimitive() || type == Long.TYPE) {
                        field.setAccessible(true);
                        arrayList.add(field);
                    }
                }
            }
        } catch (LinkageError e) {
        } catch (RuntimeException e2) {
        }
        return (Field[]) arrayList.toArray(new Field[0]);
    }

    static boolean platform(String str) {
        return str.startsWith("android.") || str.startsWith("java.") || str.startsWith("javax.") || str.startsWith("kotlin.") || str.startsWith("dalvik.") || str.startsWith("libcore.") || str.startsWith("sun.") || str.startsWith("com.android.");
    }

    private static boolean walkable(Object obj, View view) {
        if (obj == null || (obj instanceof CharSequence) || (obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof Character) || (obj instanceof Class) || (obj instanceof Enum) || (obj instanceof Context) || (obj instanceof Thread)) {
            return false;
        }
        return !(obj instanceof View) || obj == view || inside((View) obj, view);
    }

    static final class Jump implements Runnable {
        private static volatile /* synthetic */ int[] $SWITCH_TABLE$app$hushmessenger$extension$ChatJump$Outcome;
        final Bar bar;
        final View chat;
        private boolean done;
        private final Handler handler = new Handler(Looper.getMainLooper());
        final Loader loader;

        static /* synthetic */ int[] $SWITCH_TABLE$app$hushmessenger$extension$ChatJump$Outcome() {
            int[] iArr = $SWITCH_TABLE$app$hushmessenger$extension$ChatJump$Outcome;
            if (iArr != null) {
                return iArr;
            }
            int[] iArr2 = new int[Outcome.valuesCustom().length];
            try {
                iArr2[Outcome.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr2[Outcome.FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr2[Outcome.LOST.ordinal()] = ChatJump.WALK_DEPTH;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr2[Outcome.NEXT_DAY.ordinal()] = 3;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[Outcome.NOTHING_AFTER.ordinal()] = 4;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[Outcome.NO_DATES.ordinal()] = ChatJump.DATELESS_LOOKS;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[Outcome.START.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            $SWITCH_TABLE$app$hushmessenger$extension$ChatJump$Outcome = iArr2;
            return iArr2;
        }

        Jump(View view, Loader loader) {
            this.chat = view;
            this.loader = loader;
            this.bar = new Bar(view, this);
        }

        void start() {
            this.bar.show();
            this.handler.post(this);
        }

        @Override // java.lang.Runnable
        public void run() throws PackageManager.NameNotFoundException {
            if (this.done) {
                return;
            }
            try {
                if (!this.chat.isAttachedToWindow()) {
                    stop(Outcome.LOST);
                    return;
                }
                Outcome outcomeTick = this.loader.tick();
                if (outcomeTick != null) {
                    stop(outcomeTick);
                } else {
                    this.bar.update();
                    this.handler.postDelayed(this, ChatJump.TICK_MS);
                }
            } catch (Throwable th) {
                stop(Outcome.LOST);
                Settings.hookFailedPrivately(ChatJump.KEY, "The jump stopped", th);
            }
        }

        void stop(Outcome outcome) {
            if (this.done) {
                return;
            }
            this.done = true;
            this.handler.removeCallbacks(this);
            this.bar.hide();
            if (ChatJump.running == this) {
                ChatJump.running = null;
            }
            ChatJump.refreshArrow(this.chat);
            String strSaid = said(outcome);
            if (strSaid != null) {
                Toast.makeText(this.chat.getContext(), new SettingsText(this.chat.getContext()).get(strSaid, new Object[0]), 0).show();
            }
        }

        /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-ChatJump$Jump, reason: not valid java name */
        /* synthetic */ void m71lambda$0$apphushmessengerextensionChatJump$Jump() {
            stop(Outcome.LOST);
        }

        void lose() {
            this.handler.post(new Runnable() { // from class: app.hushmessenger.extension.ChatJump$Jump$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m71lambda$0$apphushmessengerextensionChatJump$Jump();
                }
            });
        }

        boolean done() {
            return this.done;
        }

        static String said(Outcome outcome) {
            switch ($SWITCH_TABLE$app$hushmessenger$extension$ChatJump$Outcome()[outcome.ordinal()]) {
                case TonePalette.NEUTRAL /* 1 */:
                    return "chat_jump_start";
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    return "chat_jump_found";
                case 3:
                    return "chat_jump_next";
                case 4:
                    return "chat_jump_none";
                case ChatJump.DATELESS_LOOKS /* 5 */:
                    return "chat_jump_no_dates";
                default:
                    return null;
            }
        }
    }

    static void showArrow(View view) throws PackageManager.NameNotFoundException {
        try {
            if (Settings.enabled(KEY) && !arrows.containsKey(view)) {
                Arrow arrow = new Arrow(view);
                arrows.put(view, arrow);
                arrow.show();
            }
        } catch (Throwable th) {
            arrows.remove(view);
            Settings.hookFailed(KEY, "Can't put the jump arrow on the chat", th);
        }
    }

    static void hideArrow(View view) {
        Arrow arrowRemove = arrows.remove(view);
        if (arrowRemove != null) {
            arrowRemove.hide();
        }
    }

    static Arrow arrowOn(View view) {
        return arrows.get(view);
    }

    static boolean pagesWanted() {
        SharedPreferences sharedPreferences = Settings.preferences;
        return sharedPreferences != null && Settings.running() && sharedPreferences.getBoolean(PAGES, false);
    }

    static void page(View view, int i) {
        final View viewListIn = listIn(view);
        if (viewListIn == null || !viewListIn.canScrollVertically(i)) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, Math.max(1, Math.round(viewListIn.getHeight() * PAGE_SHARE)) * i);
        valueAnimatorOfInt.setDuration(PAGE_MS);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        final int[] iArr = new int[1];
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: app.hushmessenger.extension.ChatJump$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) throws PackageManager.NameNotFoundException {
                ChatJump.lambda$5(iArr, viewListIn, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
    }

    static /* synthetic */ void lambda$5(int[] iArr, View view, ValueAnimator valueAnimator) throws PackageManager.NameNotFoundException {
        try {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (iIntValue != iArr[0]) {
                view.scrollBy(0, iIntValue - iArr[0]);
            }
            iArr[0] = iIntValue;
        } catch (Throwable th) {
            valueAnimator.cancel();
            Settings.hookFailed(KEY, "Can't turn the page", th);
        }
    }

    static final class Chevron extends Drawable {
        private final Paint paint = new Paint(1);
        private final Path path = new Path();
        final boolean up;

        Chevron(int i, float f, boolean z) {
            this.up = z;
            this.paint.setColor(i);
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(f);
            this.paint.setStrokeCap(Paint.Cap.ROUND);
            this.paint.setStrokeJoin(Paint.Join.ROUND);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Rect bounds = getBounds();
            float fExactCenterX = bounds.exactCenterX();
            float fExactCenterY = bounds.exactCenterY();
            float fWidth = bounds.width() * 0.3f;
            float fHeight = bounds.height() * 0.15f * (this.up ? 1 : -1);
            this.path.reset();
            float f = fExactCenterY + fHeight;
            this.path.moveTo(fExactCenterX - fWidth, f);
            this.path.lineTo(fExactCenterX, fExactCenterY - fHeight);
            this.path.lineTo(fExactCenterX + fWidth, f);
            canvas.drawPath(this.path, this.paint);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.paint.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.paint.setColorFilter(colorFilter);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void takeOut(final ViewGroup viewGroup, final View view) {
        if (viewGroup == null || view == null) {
            return;
        }
        view.setVisibility(STALL_LOOKS);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: app.hushmessenger.extension.ChatJump$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                ChatJump.lambda$6(view, viewGroup);
            }
        });
    }

    static /* synthetic */ void lambda$6(View view, ViewGroup viewGroup) {
        if (view.getParent() == viewGroup) {
            viewGroup.removeView(view);
        }
    }

    static void refreshArrow(View view) {
        Arrow arrow = arrows.get(view);
        if (arrow != null) {
            arrow.update();
        }
    }

    static final class Arrow implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener {
        private int above;
        ImageView button;
        private final View chat;
        private ViewGroup content;
        ImageView pageDown;
        ImageView pageUp;
        private int step;
        private final Rect visible = new Rect();
        private final int[] where = new int[2];

        Arrow(View view) {
            this.chat = view;
        }

        void show() {
            Arrow arrow;
            View viewFindViewById = this.chat.getRootView().findViewById(R.id.content);
            if (viewFindViewById instanceof FrameLayout) {
                this.content = (ViewGroup) viewFindViewById;
                Context context = this.chat.getContext();
                SettingsUi settingsUi = new SettingsUi(context, MaterialYouTheme.chatIsLight());
                int iDp = settingsUi.dp(40);
                int iDp2 = settingsUi.dp(11);
                this.above = settingsUi.dp(64);
                this.button = new ImageView(context);
                this.button.setImageDrawable(SettingsIcons.icon(context, "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAAAuUlEQVR42u3VSw7BYBhG4W+MNRrbRUWEVbnbV7UMxFhJ3+Y57wbOSf5LFQAAAAD8hqbW2fptt022fr9ttn6/XbZ+v322fr9Vtv69FvTp06dPnz59+vTp06dPnz59+gPp/2Ph+m26fpuuL2ACR2gCl3gCz+gEPjIJ4064SRhBwrXmEiR8n3CRIEHCc2cJI0g41UyCBAndjhIkDJFwyE9YViUnNBVGk63/mRCp/06I1X8lROsDAAAAGDMP5dIlT2gEqj8AAAAASUVORK5CYII=", settingsUi.text));
                this.button.setRotation(90.0f);
                this.button.setScaleType(ImageView.ScaleType.FIT_CENTER);
                this.button.setPadding(iDp2, iDp2, iDp2, iDp2);
                this.button.setBackground(settingsUi.interactive(settingsUi.surface, settingsUi.line, iDp / 2));
                this.button.setElevation(settingsUi.dp(3));
                this.button.setContentDescription(new SettingsText(context).get("chat_jump_first", new Object[0]));
                this.button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ChatJump$Arrow$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws PackageManager.NameNotFoundException {
                        this.f$0.m66lambda$0$apphushmessengerextensionChatJump$Arrow(view);
                    }
                });
                this.button.setOnLongClickListener(new View.OnLongClickListener() { // from class: app.hushmessenger.extension.ChatJump$Arrow$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        return this.f$0.m67lambda$1$apphushmessengerextensionChatJump$Arrow(view);
                    }
                });
                this.button.setVisibility(ChatJump.STALL_LOOKS);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDp, iDp, 8388691);
                layoutParams.setMarginStart(settingsUi.dp(12));
                layoutParams.bottomMargin = this.above;
                this.content.addView(this.button, layoutParams);
                if (!ChatJump.pagesWanted()) {
                    arrow = this;
                } else {
                    this.step = settingsUi.dp(10) + iDp;
                    arrow = this;
                    arrow.pageDown = arrow.pageButton(settingsUi, iDp, 1, "chat_page_down", this.above + this.step);
                    arrow.pageUp = arrow.pageButton(settingsUi, iDp, -1, "chat_page_up", arrow.above + (arrow.step * 2));
                }
                arrow.content.getViewTreeObserver().addOnGlobalLayoutListener(this);
                arrow.content.getViewTreeObserver().addOnScrollChangedListener(this);
                update();
            }
        }

        /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-ChatJump$Arrow, reason: not valid java name */
        /* synthetic */ void m66lambda$0$apphushmessengerextensionChatJump$Arrow(View view) throws PackageManager.NameNotFoundException {
            try {
                ChatJump.start(this.chat, 0L);
            } catch (Throwable th) {
                Settings.hookFailed(ChatJump.KEY, "Can't start the jump", th);
            }
        }

        /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-ChatJump$Arrow, reason: not valid java name */
        /* synthetic */ boolean m67lambda$1$apphushmessengerextensionChatJump$Arrow(View view) throws PackageManager.NameNotFoundException {
            try {
                view.performHapticFeedback(0);
                ChatJump.chooser.choose(view.getContext(), new Target() { // from class: app.hushmessenger.extension.ChatJump$Arrow$$ExternalSyntheticLambda0
                    @Override // app.hushmessenger.extension.ChatJump.Target
                    public final void jump(long j) {
                        this.f$0.m68lambda$2$apphushmessengerextensionChatJump$Arrow(j);
                    }
                });
                return true;
            } catch (Throwable th) {
                Settings.hookFailed(ChatJump.KEY, "Can't ask where to jump", th);
                return true;
            }
        }

        /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-ChatJump$Arrow, reason: not valid java name */
        /* synthetic */ void m68lambda$2$apphushmessengerextensionChatJump$Arrow(long j) {
            ChatJump.start(this.chat, j);
        }

        private ImageView pageButton(SettingsUi settingsUi, int i, final int i2, String str, int i3) {
            Context context = this.chat.getContext();
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(new Chevron(settingsUi.text, settingsUi.dp(ChatJump.DATELESS_LOOKS) / 2.0f, i2 < 0));
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            int iDp = settingsUi.dp(12);
            imageView.setPadding(iDp, iDp, iDp, iDp);
            imageView.setBackground(settingsUi.interactive(settingsUi.surface, settingsUi.line, i / 2));
            imageView.setElevation(settingsUi.dp(3));
            imageView.setContentDescription(new SettingsText(context).get(str, new Object[0]));
            imageView.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ChatJump$Arrow$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws PackageManager.NameNotFoundException {
                    this.f$0.m69lambda$3$apphushmessengerextensionChatJump$Arrow(i2, view);
                }
            });
            imageView.setVisibility(ChatJump.STALL_LOOKS);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i, 8388691);
            layoutParams.setMarginStart(settingsUi.dp(12));
            layoutParams.bottomMargin = i3;
            this.content.addView(imageView, layoutParams);
            return imageView;
        }

        /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-ChatJump$Arrow, reason: not valid java name */
        /* synthetic */ void m69lambda$3$apphushmessengerextensionChatJump$Arrow(int i, View view) throws PackageManager.NameNotFoundException {
            try {
                ChatJump.page(this.chat, i);
            } catch (Throwable th) {
                Settings.hookFailed(ChatJump.KEY, "Can't turn the page", th);
            }
        }

        boolean holds(int i, int i2) {
            return up(this.button, i, i2) || up(this.pageUp, i, i2) || up(this.pageDown, i, i2);
        }

        private boolean up(View view, int i, int i2) {
            return view != null && view.getVisibility() == 0 && ChatJump.contains(view, i, i2);
        }

        void update() {
            if (this.button == null || this.content == null) {
                return;
            }
            View viewListIn = this.chat.isShown() ? ChatJump.listIn(this.chat) : null;
            Jump jump = ChatJump.running;
            boolean z = false;
            boolean z2 = viewListIn != null && (jump == null || jump.chat != this.chat) && !InChatMenu.isUp(this.button);
            raise(this.button, z2 && viewListIn.canScrollVertically(-1) && viewListIn.canScrollVertically(1));
            raise(this.pageUp, z2 && viewListIn.canScrollVertically(-1));
            ImageView imageView = this.pageDown;
            if (z2 && viewListIn.canScrollVertically(1)) {
                z = true;
            }
            raise(imageView, z);
        }

        private static void raise(View view, boolean z) {
            if (view == null) {
                return;
            }
            int i = z ? 0 : ChatJump.STALL_LOOKS;
            if (view.getVisibility() != i) {
                view.setVisibility(i);
            }
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            update();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.button == null || this.content == null) {
                return;
            }
            this.content.getWindowVisibleDisplayFrame(this.visible);
            this.content.getLocationOnScreen(this.where);
            int iMax = Math.max(0, (this.where[1] + this.content.getHeight()) - this.visible.bottom);
            place(this.button, this.above + iMax);
            place(this.pageDown, this.above + iMax + this.step);
            place(this.pageUp, iMax + this.above + (this.step * 2));
            update();
        }

        private static void place(View view, int i) {
            if (view == null) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            if (layoutParams.bottomMargin != i) {
                layoutParams.bottomMargin = i;
                view.setLayoutParams(layoutParams);
            }
        }

        void hide() {
            if (this.content == null) {
                return;
            }
            this.content.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.content.getViewTreeObserver().removeOnScrollChangedListener(this);
            ChatJump.takeOut(this.content, this.button);
            ChatJump.takeOut(this.content, this.pageUp);
            ChatJump.takeOut(this.content, this.pageDown);
            this.content = null;
            this.button = null;
            this.pageUp = null;
            this.pageDown = null;
        }
    }

    static final class Bar implements ViewTreeObserver.OnGlobalLayoutListener {
        LinearLayout bar;
        Button cancel;
        private final View chat;
        private ViewGroup content;
        private final Jump jump;
        TextView status;
        private final Rect visible = new Rect();
        private final int[] where = new int[2];

        Bar(View view, Jump jump) {
            this.chat = view;
            this.jump = jump;
        }

        void show() {
            View viewFindViewById = this.chat.getRootView().findViewById(R.id.content);
            if (viewFindViewById instanceof FrameLayout) {
                this.content = (ViewGroup) viewFindViewById;
                Context context = this.chat.getContext();
                SettingsUi settingsUi = new SettingsUi(context, MaterialYouTheme.chatIsLight());
                this.bar = settingsUi.row();
                this.bar.setBackground(settingsUi.topEdge(settingsUi.background));
                this.bar.setGravity(16);
                this.bar.setPadding(settingsUi.dp(16), settingsUi.dp(9), settingsUi.dp(16), settingsUi.dp(ChatJump.STALL_LOOKS));
                this.bar.setOnTouchListener(new View.OnTouchListener() { // from class: app.hushmessenger.extension.ChatJump$Bar$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return ChatJump.Bar.lambda$0(view, motionEvent);
                    }
                });
                this.status = settingsUi.text("", 15, settingsUi.text, false);
                this.bar.addView(this.status, new LinearLayout.LayoutParams(0, -2, 1.0f));
                this.cancel = settingsUi.button(new SettingsText(context).get("chat_jump_cancel", new Object[0]));
                this.cancel.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.ChatJump$Bar$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m70lambda$1$apphushmessengerextensionChatJump$Bar(view);
                    }
                });
                this.bar.addView(this.cancel);
                update();
                this.bar.setAccessibilityPaneTitle(this.status.getText());
                this.content.addView(this.bar, new FrameLayout.LayoutParams(-1, -2, ChatJump.SEEK_LOOKS));
                this.content.getViewTreeObserver().addOnGlobalLayoutListener(this);
                ChatJump.refreshArrow(this.chat);
            }
        }

        static /* synthetic */ boolean lambda$0(View view, MotionEvent motionEvent) {
            return true;
        }

        /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-ChatJump$Bar, reason: not valid java name */
        /* synthetic */ void m70lambda$1$apphushmessengerextensionChatJump$Bar(View view) {
            this.jump.stop(Outcome.CANCELLED);
        }

        void update() {
            String str;
            if (this.status == null) {
                return;
            }
            SettingsText settingsText = new SettingsText(this.chat.getContext());
            int iCount = this.jump.loader.count();
            TextView textView = this.status;
            if (this.jump.loader.seeking) {
                str = settingsText.get("chat_jump_seeking", new Object[0]);
            } else {
                str = iCount > 0 ? settingsText.get("chat_jump_loading", Integer.valueOf(iCount)) : settingsText.get("chat_jump_loading_plain", new Object[0]);
            }
            textView.setText(str);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.bar == null || this.content == null) {
                return;
            }
            this.content.getWindowVisibleDisplayFrame(this.visible);
            this.content.getLocationOnScreen(this.where);
            int iMax = Math.max(0, (this.where[1] + this.content.getHeight()) - this.visible.bottom);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.bar.getLayoutParams();
            if (layoutParams.bottomMargin == iMax) {
                return;
            }
            layoutParams.bottomMargin = iMax;
            this.bar.setLayoutParams(layoutParams);
        }

        void hide() {
            if (this.content == null) {
                return;
            }
            this.content.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            ChatJump.takeOut(this.content, this.bar);
            this.content = null;
            this.bar = null;
            this.status = null;
            this.cancel = null;
        }
    }

    static final class Watching implements InvocationHandler {
        private View chat;
        private long date;
        private View dateChat;
        private float downX;
        private float downY;
        private boolean held;
        private MotionEvent last;
        final Window.Callback original;
        private View title;
        final Window window;
        private final Handler handler = new Handler(Looper.getMainLooper());
        private final Runnable fire = new Runnable() { // from class: app.hushmessenger.extension.ChatJump$Watching$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.fire();
            }
        };

        Watching(Window window, Window.Callback callback) {
            this.window = window;
            this.original = callback;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                String name = method.getName();
                switch (name.hashCode()) {
                    case -1295482945:
                        if (name.equals("equals")) {
                            Watching watching = ChatJump.watching(objArr[0]);
                            if (objArr[0] != obj) {
                                if (!this.original.equals(watching != null ? watching.original : objArr[0])) {
                                    return false;
                                }
                            }
                            return true;
                        }
                        break;
                    case 147696667:
                        if (name.equals("hashCode")) {
                            return Integer.valueOf(this.original.hashCode());
                        }
                        break;
                }
                return this.original.toString();
            }
            if ("dispatchTouchEvent".equals(method.getName()) && objArr != null && objArr.length == 1 && (objArr[0] instanceof MotionEvent)) {
                try {
                    if (touch((MotionEvent) objArr[0])) {
                        return true;
                    }
                } catch (Throwable th) {
                    forget();
                    this.held = false;
                    Settings.hookFailed(ChatJump.KEY, "Can't read the long press on the chat's name", th);
                }
            }
            method.setAccessible(true);
            try {
                return method.invoke(this.original, objArr);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }

        boolean touch(MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                forget();
                this.held = false;
                View viewPeekDecorView = this.window.peekDecorView();
                if (viewPeekDecorView == null || ChatJump.chats.isEmpty() || !Settings.wouldUse(ChatJump.KEY)) {
                    return false;
                }
                this.downX = motionEvent.getRawX();
                this.downY = motionEvent.getRawY();
                View viewTitleAt = ChatJump.titleAt(viewPeekDecorView, (int) this.downX, (int) this.downY);
                View viewChatFor = viewTitleAt != null ? ChatJump.chatFor(viewTitleAt) : null;
                if (viewChatFor == null) {
                    dated(viewPeekDecorView, (int) this.downX, (int) this.downY);
                    return false;
                }
                this.title = viewTitleAt;
                this.chat = viewChatFor;
                keep(motionEvent);
                this.handler.postDelayed(this.fire, ViewConfiguration.getLongPressTimeout());
                return false;
            }
            if (this.held) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.held = false;
                }
                return true;
            }
            if (this.title == null && this.dateChat == null) {
                return false;
            }
            if (actionMasked == 2) {
                float scaledTouchSlop = ViewConfiguration.get((this.title != null ? this.title : this.dateChat).getContext()).getScaledTouchSlop();
                if (Math.abs(motionEvent.getRawX() - this.downX) > scaledTouchSlop || Math.abs(motionEvent.getRawY() - this.downY) > scaledTouchSlop) {
                    forget();
                } else if (this.title != null) {
                    keep(motionEvent);
                }
            } else if (actionMasked == 1) {
                View view = this.dateChat;
                long j = this.date;
                forget();
                if (view != null) {
                    tapped(view, j);
                }
            } else if (actionMasked != 6) {
                forget();
            }
            return false;
        }

        private void dated(View view, int i, int i2) {
            Iterator it = ChatJump.chats.iterator();
            while (it.hasNext()) {
                View view2 = (View) ((WeakReference) it.next()).get();
                if (view2 != null && view2.isShown() && view2.getRootView() == view.getRootView()) {
                    long jDateAt = ChatJump.dateAt(view2, i, i2);
                    if (jDateAt != 0) {
                        this.dateChat = view2;
                        this.date = jDateAt;
                        return;
                    }
                }
            }
        }

        private void tapped(final View view, long j) {
            if (Settings.enabled(ChatJump.KEY)) {
                ChatJump.picker.pick(this.window.getContext(), j, new Target() { // from class: app.hushmessenger.extension.ChatJump$Watching$$ExternalSyntheticLambda2
                    @Override // app.hushmessenger.extension.ChatJump.Target
                    public final void jump(long j2) {
                        ChatJump.start(view, j2);
                    }
                });
            }
        }

        private void keep(MotionEvent motionEvent) {
            if (this.last != null) {
                this.last.recycle();
            }
            this.last = MotionEvent.obtain(motionEvent);
        }

        private void forget() {
            this.handler.removeCallbacks(this.fire);
            if (this.last != null) {
                this.last.recycle();
            }
            this.last = null;
            this.title = null;
            this.chat = null;
            this.dateChat = null;
            this.date = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fire() {
            final View view = this.chat;
            View view2 = this.title;
            MotionEvent motionEvent = this.last;
            if (view == null || view2 == null || motionEvent == null) {
                return;
            }
            try {
                this.last = null;
                forget();
                if (Settings.enabled(ChatJump.KEY)) {
                    this.held = true;
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    try {
                        this.original.dispatchTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                        view2.performHapticFeedback(0);
                        ChatJump.chooser.choose(this.window.getContext(), new Target() { // from class: app.hushmessenger.extension.ChatJump$Watching$$ExternalSyntheticLambda1
                            @Override // app.hushmessenger.extension.ChatJump.Target
                            public final void jump(long j) {
                                ChatJump.start(view, j);
                            }
                        });
                    } catch (Throwable th) {
                        motionEventObtain.recycle();
                        throw th;
                    }
                } else {
                    motionEvent.recycle();
                }
            } catch (Throwable th2) {
                try {
                    Settings.hookFailed(ChatJump.KEY, "Can't ask where to jump", th2);
                } finally {
                    motionEvent.recycle();
                }
            }
        }
    }
}
