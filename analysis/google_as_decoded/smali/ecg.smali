.class public final Lecg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lebz;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Landroid/content/Context;

.field private final c:Lhdy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflq;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lecg;->a:Llph;

    .line 4
    .line 5
    return-void
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Landroid/content/Context;Lhdy;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lecg;->c:Lhdy;

    .line 5
    .line 6
    iput-object p1, p0, Lecg;->b:Landroid/content/Context;

    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method


# virtual methods
.method public final a(Landroid/content/ClipData;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lecg;->c:Lhdy;

    .line 2
    .line 3
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lecb;

    .line 8
    .line 9
    iget-boolean v0, v0, Lecb;->a:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Lecf;

    .line 14
    .line 15
    invoke-direct {v0, p0, p1}, Lecf;-><init>(Lecg;Landroid/content/ClipData;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, Ldwy;->f(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method
