.class public final Lhew;
.super Lhdv;
.source "PG"


# static fields
.field static final a:Lhee;


# instance fields
.field public final b:Lhei;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/16 v0, 0x3c

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lhee;

    .line 8
    .line 9
    const-string v2, "PcsGrpc__idle_timeout_seconds"

    .line 10
    .line 11
    invoke-direct {v1, v2, v0}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 12
    .line 13
    .line 14
    sput-object v1, Lhew;->a:Lhee;

    .line 15
    .line 16
    return-void
    .line 17
    .line 18
.end method

.method public constructor <init>(Lhei;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lhdv;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhew;->b:Lhei;

    .line 5
    .line 6
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final synthetic a()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lhet;

    .line 2
    .line 3
    invoke-direct {v0}, Lhet;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x708

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lhet;->a(I)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lhew;->b:Lhei;

    .line 12
    .line 13
    sget-object v1, Lhew;->a:Lhee;

    .line 14
    .line 15
    invoke-static {p0, v1}, Lhfc;->e(Lhei;Lhee;)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    invoke-virtual {v0, p0}, Lhet;->a(I)V

    .line 24
    .line 25
    .line 26
    iget-byte p0, v0, Lhet;->b:B

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    if-ne p0, v1, :cond_0

    .line 30
    .line 31
    new-instance p0, Lheu;

    .line 32
    .line 33
    iget v0, v0, Lhet;->a:I

    .line 34
    .line 35
    invoke-direct {p0, v0}, Lheu;-><init>(I)V

    .line 36
    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 40
    .line 41
    const-string v0, "Missing required properties: idleTimeoutSeconds"

    .line 42
    .line 43
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p0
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
