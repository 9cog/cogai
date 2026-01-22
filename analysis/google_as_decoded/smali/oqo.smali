.class public final Loqo;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Lman;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Lman;I)V
    .locals 0

    .line 1
    iput p2, p0, Loqo;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Loqo;->a:Lman;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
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
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Loqo;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Ljava/lang/Throwable;

    .line 7
    .line 8
    iget-object p0, p0, Loqo;->a:Lman;

    .line 9
    .line 10
    invoke-interface {p0, v1}, Lman;->cancel(Z)Z

    .line 11
    .line 12
    .line 13
    sget-object p0, Locn;->a:Locn;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    check-cast p1, Ljava/lang/Throwable;

    .line 17
    .line 18
    iget-object p0, p0, Loqo;->a:Lman;

    .line 19
    .line 20
    invoke-interface {p0, v1}, Lman;->cancel(Z)Z

    .line 21
    .line 22
    .line 23
    sget-object p0, Locn;->a:Locn;

    .line 24
    .line 25
    return-object p0
.end method
