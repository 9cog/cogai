.class final Lnpw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field final synthetic b:Ljava/lang/Object;

.field final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public constructor <init>(Lnpy;Lnkf;Lniy;I)V
    .locals 0

    .line 1
    iput p4, p0, Lnpw;->d:I

    iput-object p2, p0, Lnpw;->a:Ljava/lang/Object;

    iput-object p3, p0, Lnpw;->b:Ljava/lang/Object;

    iput-object p1, p0, Lnpw;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lnpz;Logl;Lniy;I)V
    .locals 0

    .line 2
    iput p4, p0, Lnpw;->d:I

    iput-object p2, p0, Lnpw;->b:Ljava/lang/Object;

    iput-object p3, p0, Lnpw;->a:Ljava/lang/Object;

    iput-object p1, p0, Lnpw;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lnpw;->d:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lnpw;->a:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v1, p0, Lnpw;->b:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object p0, p0, Lnpw;->c:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lnpz;

    .line 12
    .line 13
    iget-object p0, p0, Lnpz;->b:Lnfz;

    .line 14
    .line 15
    check-cast v1, Logl;

    .line 16
    .line 17
    check-cast v0, Lniy;

    .line 18
    .line 19
    invoke-virtual {p0, v1, v0}, Lnfz;->e(Logl;Lniy;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v0, p0, Lnpw;->b:Ljava/lang/Object;

    .line 24
    .line 25
    iget-object v1, p0, Lnpw;->a:Ljava/lang/Object;

    .line 26
    .line 27
    iget-object p0, p0, Lnpw;->c:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, Lnpy;

    .line 30
    .line 31
    iget-object p0, p0, Lnpy;->c:Logl;

    .line 32
    .line 33
    check-cast v1, Lnkf;

    .line 34
    .line 35
    check-cast v0, Lniy;

    .line 36
    .line 37
    invoke-virtual {p0, v1, v0}, Logl;->ad(Lnkf;Lniy;)V

    .line 38
    .line 39
    .line 40
    return-void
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
