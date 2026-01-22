.class public final Lkzq;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Ljava/security/SecureRandom;

.field public static final b:Ljava/lang/ThreadLocal;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lkzo;

    .line 2
    .line 3
    invoke-direct {v0}, Lkzo;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lkzq;->a()Ljava/security/SecureRandom;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lkzq;->a:Ljava/security/SecureRandom;

    .line 11
    .line 12
    new-instance v0, Lkzp;

    .line 13
    .line 14
    invoke-direct {v0}, Lkzp;-><init>()V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lkzn;

    .line 18
    .line 19
    invoke-direct {v0}, Lkzn;-><init>()V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lkzq;->b:Ljava/lang/ThreadLocal;

    .line 23
    .line 24
    return-void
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public static a()Ljava/security/SecureRandom;
    .locals 1

    .line 1
    new-instance v0, Ljava/security/SecureRandom;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/security/SecureRandom;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/security/SecureRandom;->nextLong()J

    .line 7
    .line 8
    .line 9
    return-object v0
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
