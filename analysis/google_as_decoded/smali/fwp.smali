.class public final Lfwp;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llph;

.field public static final b:Ljava/lang/String;


# instance fields
.field public final c:Lfwr;

.field public final d:Landroid/util/LruCache;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lflt;->a:Llph;

    .line 2
    .line 3
    const-string v1, "people(...)"

    .line 4
    .line 5
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lfwp;->a:Llph;

    .line 9
    .line 10
    const-string v0, "fwp"

    .line 11
    .line 12
    sput-object v0, Lfwp;->b:Ljava/lang/String;

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Lfwr;)V
    .locals 1

    .line 1
    const-string v0, "signatureCalculator"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lfwp;->c:Lfwr;

    .line 10
    .line 11
    new-instance p1, Landroid/util/LruCache;

    .line 12
    .line 13
    const/16 v0, 0x7d0

    .line 14
    .line 15
    invoke-direct {p1, v0}, Landroid/util/LruCache;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lfwp;->d:Landroid/util/LruCache;

    .line 19
    .line 20
    return-void
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
