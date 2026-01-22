.class public final Lkvg;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lknj;

.field private static final b:Lknj;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lknj;

    .line 2
    .line 3
    invoke-direct {v0}, Lknj;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lkvg;->b:Lknj;

    .line 7
    .line 8
    invoke-static {}, Lkwg;->b()Lkwe;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-interface {v1, v0, v3}, Lkwe;->a(Lknj;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    check-cast v1, Lkwg;

    .line 21
    .line 22
    invoke-virtual {v1}, Lkwg;->e()Lkwg;

    .line 23
    .line 24
    .line 25
    new-instance v1, Lknj;

    .line 26
    .line 27
    invoke-direct {v1}, Lknj;-><init>()V

    .line 28
    .line 29
    .line 30
    sput-object v1, Lkvg;->a:Lknj;

    .line 31
    .line 32
    const/4 v3, 0x2

    .line 33
    new-array v3, v3, [Lknj;

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    aput-object v0, v3, v4

    .line 37
    .line 38
    aput-object v1, v3, v2

    .line 39
    .line 40
    invoke-static {v3}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 41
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
