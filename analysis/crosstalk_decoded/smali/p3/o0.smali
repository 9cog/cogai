.class public final Lp3/o0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final k:Lp3/q;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/lang/String;

.field private final c:Lp3/i0;

.field private final d:Lx5/n;

.field private final e:Lw3/l;

.field private final f:Lw3/l;

.field private final g:Ljava/lang/String;

.field private final h:I

.field private final i:Ljava/util/Map;

.field private final j:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "optional-module-barcode"

    const-string v1, "com.google.android.gms.vision.barcode"

    invoke-static {v0, v1}, Lp3/q;->c(Ljava/lang/Object;Ljava/lang/Object;)Lp3/q;

    move-result-object v0

    sput-object v0, Lp3/o0;->k:Lp3/q;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lx5/n;Lp3/i0;Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lp3/o0;->i:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lp3/o0;->j:Ljava/util/Map;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lp3/o0;->a:Ljava/lang/String;

    invoke-static {p1}, Lx5/c;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lp3/o0;->b:Ljava/lang/String;

    iput-object p2, p0, Lp3/o0;->d:Lx5/n;

    iput-object p3, p0, Lp3/o0;->c:Lp3/i0;

    invoke-static {}, Lp3/y0;->a()Lp3/y0;

    iput-object p4, p0, Lp3/o0;->g:Ljava/lang/String;

    invoke-static {}, Lx5/g;->a()Lx5/g;

    move-result-object p3

    new-instance v0, Lp3/m0;

    invoke-direct {v0, p0}, Lp3/m0;-><init>(Lp3/o0;)V

    invoke-virtual {p3, v0}, Lx5/g;->b(Ljava/util/concurrent/Callable;)Lw3/l;

    move-result-object p3

    iput-object p3, p0, Lp3/o0;->e:Lw3/l;

    invoke-static {}, Lx5/g;->a()Lx5/g;

    move-result-object p3

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lp3/n0;

    invoke-direct {v0, p2}, Lp3/n0;-><init>(Lx5/n;)V

    invoke-virtual {p3, v0}, Lx5/g;->b(Ljava/util/concurrent/Callable;)Lw3/l;

    move-result-object p2

    iput-object p2, p0, Lp3/o0;->f:Lw3/l;

    sget-object p2, Lp3/o0;->k:Lp3/q;

    invoke-virtual {p2, p4}, Lp3/q;->containsKey(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    invoke-virtual {p2, p4}, Lp3/q;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-static {p1, p2}, Lcom/google/android/gms/dynamite/DynamiteModule;->b(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, -0x1

    :goto_0
    iput p1, p0, Lp3/o0;->h:I

    return-void
.end method


# virtual methods
.method final synthetic a()Ljava/lang/String;
    .locals 2

    invoke-static {}, Lb3/o;->a()Lb3/o;

    move-result-object v0

    iget-object v1, p0, Lp3/o0;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lb3/o;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
