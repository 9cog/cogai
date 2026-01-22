.class Ls8/c$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf7/k$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls8/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ls8/c;


# direct methods
.method constructor <init>(Ls8/c;)V
    .locals 0

    iput-object p1, p0, Ls8/c$c;->a:Ls8/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    iget-object p1, p0, Ls8/c$c;->a:Ls8/c;

    invoke-static {p1}, Ls8/c;->h(Ls8/c;)V

    return-void
.end method

.method public notImplemented()V
    .locals 1

    iget-object v0, p0, Ls8/c$c;->a:Ls8/c;

    invoke-static {v0}, Ls8/c;->h(Ls8/c;)V

    return-void
.end method

.method public success(Ljava/lang/Object;)V
    .locals 0

    iget-object p1, p0, Ls8/c$c;->a:Ls8/c;

    invoke-static {p1}, Ls8/c;->h(Ls8/c;)V

    return-void
.end method
