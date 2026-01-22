.class public final Llrb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llqs;


# instance fields
.field private final a:Ljava/util/logging/Level;

.field private final b:Ljava/util/Set;

.field private final c:Llqa;

.field private final d:I


# direct methods
.method private constructor <init>()V
    .locals 4

    .line 2
    sget-object v0, Ljava/util/logging/Level;->ALL:Ljava/util/logging/Level;

    sget-object v1, Llrd;->a:Ljava/util/Set;

    sget-object v2, Llrd;->b:Llqa;

    const/4 v3, 0x2

    invoke-direct {p0, v3, v0, v1, v2}, Llrb;-><init>(ILjava/util/logging/Level;Ljava/util/Set;Llqa;)V

    return-void
.end method

.method public constructor <init>(ILjava/util/logging/Level;Ljava/util/Set;Llqa;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x2

    iput p1, p0, Llrb;->d:I

    iput-object p2, p0, Llrb;->a:Ljava/util/logging/Level;

    iput-object p3, p0, Llrb;->b:Ljava/util/Set;

    iput-object p4, p0, Llrb;->c:Llqa;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Llpp;
    .locals 6

    .line 1
    iget-object v3, p0, Llrb;->a:Ljava/util/logging/Level;

    .line 2
    .line 3
    iget-object v4, p0, Llrb;->b:Ljava/util/Set;

    .line 4
    .line 5
    iget-object v5, p0, Llrb;->c:Llqa;

    .line 6
    .line 7
    new-instance p0, Llrd;

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    move-object v0, p0

    .line 11
    move-object v1, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Llrd;-><init>(Ljava/lang/String;ILjava/util/logging/Level;Ljava/util/Set;Llqa;)V

    .line 13
    .line 14
    .line 15
    return-object p0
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

.method public final b(Z)Llrb;
    .locals 3

    .line 1
    new-instance v0, Llrb;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sget-object p1, Ljava/util/logging/Level;->ALL:Ljava/util/logging/Level;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object p1, Ljava/util/logging/Level;->OFF:Ljava/util/logging/Level;

    .line 9
    .line 10
    :goto_0
    iget-object v1, p0, Llrb;->b:Ljava/util/Set;

    .line 11
    .line 12
    iget-object p0, p0, Llrb;->c:Llqa;

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    invoke-direct {v0, v2, p1, v1, p0}, Llrb;-><init>(ILjava/util/logging/Level;Ljava/util/Set;Llqa;)V

    .line 16
    .line 17
    .line 18
    return-object v0
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
