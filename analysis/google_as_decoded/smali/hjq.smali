.class public final Lhjq;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lhjq;


# instance fields
.field public final b:Landroid/os/Looper;

.field public final c:Lhie;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lhie;

    .line 2
    .line 3
    invoke-direct {v0}, Lhie;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    new-instance v2, Lhjq;

    .line 11
    .line 12
    invoke-direct {v2, v0, v1}, Lhjq;-><init>(Lhie;Landroid/os/Looper;)V

    .line 13
    .line 14
    .line 15
    sput-object v2, Lhjq;->a:Lhjq;

    .line 16
    .line 17
    return-void
    .line 18
.end method

.method public constructor <init>(Lhie;Landroid/os/Looper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhjq;->c:Lhie;

    .line 5
    .line 6
    iput-object p2, p0, Lhjq;->b:Landroid/os/Looper;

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
