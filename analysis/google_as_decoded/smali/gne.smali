.class public final Lgne;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llak;

.field public static final b:Llak;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Llap;

    .line 2
    .line 3
    invoke-direct {v0}, Llap;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    const-wide/16 v2, 0x7

    .line 9
    .line 10
    invoke-virtual {v0, v2, v3, v1}, Llap;->e(JLjava/util/concurrent/TimeUnit;)V

    .line 11
    .line 12
    .line 13
    const-wide/16 v4, 0x96

    .line 14
    .line 15
    invoke-virtual {v0, v4, v5}, Llap;->g(J)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Llap;->a()Llak;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lgne;->a:Llak;

    .line 23
    .line 24
    new-instance v0, Llap;

    .line 25
    .line 26
    invoke-direct {v0}, Llap;-><init>()V

    .line 27
    .line 28
    .line 29
    sget-object v1, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 30
    .line 31
    invoke-virtual {v0, v2, v3, v1}, Llap;->e(JLjava/util/concurrent/TimeUnit;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v4, v5}, Llap;->g(J)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Llap;->a()Llak;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lgne;->b:Llak;

    .line 42
    .line 43
    return-void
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
