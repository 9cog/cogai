.class public final Lp9/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx6/a;
.implements Lf7/k$c;
.implements Ly6/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp9/b$a;
    }
.end annotation


# static fields
.field public static final i:Lp9/b$a;


# instance fields
.field private e:Lf7/k;

.field private f:Landroid/view/View;

.field private g:Landroid/app/Activity;

.field private final h:Landroid/view/View$OnDragListener;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lp9/b$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lp9/b$a;-><init>(Lkotlin/jvm/internal/g;)V

    sput-object v0, Lp9/b;->i:Lp9/b$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lp9/a;

    invoke-direct {v0, p0}, Lp9/a;-><init>(Lp9/b;)V

    iput-object v0, p0, Lp9/b;->h:Landroid/view/View$OnDragListener;

    return-void
.end method

.method public static synthetic a(Lp9/b;Landroid/view/View;Landroid/view/DragEvent;)Z
    .locals 0

    invoke-static {p0, p1, p2}, Lp9/b;->b(Lp9/b;Landroid/view/View;Landroid/view/DragEvent;)Z

    move-result p0

    return p0
.end method

.method private static final b(Lp9/b;Landroid/view/View;Landroid/view/DragEvent;)Z
    .locals 5

    const-string p1, "this$0"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lp9/b;->e:Lf7/k;

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    invoke-virtual {p2}, Landroid/view/DragEvent;->getAction()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x2

    if-eq v1, v3, :cond_4

    const/4 v4, 0x3

    if-eq v1, v4, :cond_3

    const/4 p0, 0x5

    if-eq v1, p0, :cond_2

    const/4 p0, 0x6

    if-eq v1, p0, :cond_1

    goto :goto_1

    :cond_1
    const/4 p0, 0x0

    const-string p2, "exited"

    goto :goto_0

    :cond_2
    new-array p0, v3, [Ljava/lang/Float;

    invoke-virtual {p2}, Landroid/view/DragEvent;->getX()F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    aput-object v1, p0, v0

    invoke-virtual {p2}, Landroid/view/DragEvent;->getY()F

    move-result p2

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    aput-object p2, p0, v2

    invoke-static {p0}, Lp7/l;->f([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    const-string p2, "entered"

    goto :goto_0

    :cond_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x18

    if-lt v0, v1, :cond_5

    invoke-static {p2}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    iget-object v0, p0, Lp9/b;->g:Landroid/app/Activity;

    invoke-static {v0}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-direct {p0, p2, p1, v0}, Lp9/b;->c(Landroid/view/DragEvent;Lf7/k;Landroid/app/Activity;)V

    goto :goto_1

    :cond_4
    new-array p0, v3, [Ljava/lang/Float;

    invoke-virtual {p2}, Landroid/view/DragEvent;->getX()F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    aput-object v1, p0, v0

    invoke-virtual {p2}, Landroid/view/DragEvent;->getY()F

    move-result p2

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    aput-object p2, p0, v2

    invoke-static {p0}, Lp7/l;->f([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    const-string p2, "updated"

    :goto_0
    invoke-virtual {p1, p2, p0}, Lf7/k;->c(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_5
    :goto_1
    return v2
.end method

.method private final c(Landroid/view/DragEvent;Lf7/k;Landroid/app/Activity;)V
    .locals 5

    invoke-static {p3, p1}, Landroidx/appcompat/widget/p0;->a(Landroid/app/Activity;Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions;

    move-result-object p3

    if-nez p3, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    invoke-virtual {p1}, Landroid/view/DragEvent;->getClipData()Landroid/content/ClipData;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/ClipData;->getItemCount()I

    move-result v2

    :goto_0
    if-ge v1, v2, :cond_2

    invoke-virtual {p1}, Landroid/view/DragEvent;->getClipData()Landroid/content/ClipData;

    move-result-object v3

    invoke-virtual {v3, v1}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "toString(...)"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {p3}, Landroid/view/DragAndDropPermissions;->release()V

    const-string p1, "performOperation"

    invoke-virtual {p2, p1, v0}, Lf7/k;->c(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public onAttachedToActivity(Ly6/c;)V
    .locals 2

    const-string v0, "binding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Ly6/c;->getActivity()Landroid/app/Activity;

    move-result-object v0

    const v1, 0x1020002

    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    if-nez v0, :cond_0

    const-string p1, "DesktopDropPlugin"

    const-string v0, "onAttachedToActivity: can not find android.R.id.content"

    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    iget-object v1, p0, Lp9/b;->h:Landroid/view/View$OnDragListener;

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnDragListener(Landroid/view/View$OnDragListener;)V

    iput-object v0, p0, Lp9/b;->f:Landroid/view/View;

    invoke-interface {p1}, Ly6/c;->getActivity()Landroid/app/Activity;

    move-result-object p1

    iput-object p1, p0, Lp9/b;->g:Landroid/app/Activity;

    return-void
.end method

.method public onAttachedToEngine(Lx6/a$b;)V
    .locals 2

    const-string v0, "flutterPluginBinding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lf7/k;

    invoke-virtual {p1}, Lx6/a$b;->b()Lf7/c;

    move-result-object p1

    const-string v1, "desktop_drop"

    invoke-direct {v0, p1, v1}, Lf7/k;-><init>(Lf7/c;Ljava/lang/String;)V

    iput-object v0, p0, Lp9/b;->e:Lf7/k;

    invoke-virtual {v0, p0}, Lf7/k;->e(Lf7/k$c;)V

    return-void
.end method

.method public onDetachedFromActivity()V
    .locals 2

    iget-object v0, p0, Lp9/b;->f:Landroid/view/View;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnDragListener(Landroid/view/View$OnDragListener;)V

    :cond_0
    iput-object v1, p0, Lp9/b;->g:Landroid/app/Activity;

    return-void
.end method

.method public onDetachedFromActivityForConfigChanges()V
    .locals 0

    return-void
.end method

.method public onDetachedFromEngine(Lx6/a$b;)V
    .locals 1

    const-string v0, "binding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lp9/b;->e:Lf7/k;

    if-eqz p1, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lf7/k;->e(Lf7/k$c;)V

    :cond_0
    return-void
.end method

.method public onMethodCall(Lf7/j;Lf7/k$d;)V
    .locals 1

    const-string v0, "call"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "result"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2}, Lf7/k$d;->notImplemented()V

    return-void
.end method

.method public onReattachedToActivityForConfigChanges(Ly6/c;)V
    .locals 1

    const-string v0, "binding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
