.class public final Lnki;
.super Ljava/lang/RuntimeException;
.source "PG"


# static fields
.field private static final serialVersionUID:J = 0x1b131cbf794914f0L


# instance fields
.field public final a:Lnkf;

.field public final b:Lniy;


# direct methods
.method public constructor <init>(Lnkf;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lnki;-><init>(Lnkf;Lniy;)V

    return-void
.end method

.method public constructor <init>(Lnkf;Lniy;)V
    .locals 1

    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lnki;-><init>(Lnkf;Lniy;Z)V

    return-void
.end method

.method public constructor <init>(Lnkf;Lniy;Z)V
    .locals 3

    .line 3
    invoke-static {p1}, Lnkf;->g(Lnkf;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p1, Lnkf;->p:Ljava/lang/Throwable;

    const/4 v2, 0x1

    invoke-direct {p0, v0, v1, v2, p3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ZZ)V

    iput-object p1, p0, Lnki;->a:Lnkf;

    iput-object p2, p0, Lnki;->b:Lniy;

    return-void
.end method
