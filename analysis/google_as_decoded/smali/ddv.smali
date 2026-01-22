.class final Lddv;
.super Landroid/content/BroadcastReceiver;
.source "PG"


# instance fields
.field final synthetic a:Lddw;


# direct methods
.method public constructor <init>(Lddw;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lddv;->a:Lddw;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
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
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    .line 1
    const-string p1, "extra_call_state"

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    sget-object p2, Lddn;->a:Llgq;

    .line 9
    .line 10
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p2, v0}, Llgq;->contains(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    const-string v0, "Extra value wasn\'t sent or not valid!"

    .line 19
    .line 20
    invoke-static {p2, v0}, Lhgz;->ab(ZLjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    new-instance p2, Lddu;

    .line 24
    .line 25
    invoke-direct {p2, p0, p1}, Lddu;-><init>(Lddv;I)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lddv;->a:Lddw;

    .line 29
    .line 30
    iget-object p0, p0, Lddw;->c:Lmaq;

    .line 31
    .line 32
    invoke-interface {p0, p2}, Lmaq;->execute(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void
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
