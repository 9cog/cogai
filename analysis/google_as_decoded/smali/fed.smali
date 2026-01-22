.class final Lfed;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Lfef;


# direct methods
.method public constructor <init>(Lfef;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lfed;->a:Lfef;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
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
.method public final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object p0, p0, Lfed;->a:Lfef;

    .line 8
    .line 9
    iput-boolean v0, p0, Lfef;->a:Z

    .line 10
    .line 11
    sget-object p0, Lflv;->a:Llph;

    .line 12
    .line 13
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v0, "Default work profile enabled: %b"

    .line 18
    .line 19
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    sget-object p0, Locn;->a:Locn;

    .line 23
    .line 24
    return-object p0
    .line 25
.end method
