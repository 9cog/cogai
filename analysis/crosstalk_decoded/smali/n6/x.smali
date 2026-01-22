.class public final synthetic Ln6/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lf7/k$d;

.field public final synthetic f:Lo6/c;


# direct methods
.method public synthetic constructor <init>(Lf7/k$d;Lo6/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln6/x;->e:Lf7/k$d;

    iput-object p2, p0, Ln6/x;->f:Lo6/c;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Ln6/x;->e:Lf7/k$d;

    iget-object v1, p0, Ln6/x;->f:Lo6/c;

    invoke-static {v0, v1}, Ln6/v$f;->a(Lf7/k$d;Lo6/c;)V

    return-void
.end method
