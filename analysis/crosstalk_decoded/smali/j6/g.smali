.class public final synthetic Lj6/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lj6/i;

.field public final synthetic f:Lf7/j;

.field public final synthetic g:Lf7/k$d;


# direct methods
.method public synthetic constructor <init>(Lj6/i;Lf7/j;Lf7/k$d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj6/g;->e:Lj6/i;

    iput-object p2, p0, Lj6/g;->f:Lf7/j;

    iput-object p3, p0, Lj6/g;->g:Lf7/k$d;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lj6/g;->e:Lj6/i;

    iget-object v1, p0, Lj6/g;->f:Lf7/j;

    iget-object v2, p0, Lj6/g;->g:Lf7/k$d;

    invoke-static {v0, v1, v2}, Lj6/i;->b(Lj6/i;Lf7/j;Lf7/k$d;)V

    return-void
.end method
