.class public final synthetic Lj6/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lj6/i;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lj6/i;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj6/f;->e:Lj6/i;

    iput-object p2, p0, Lj6/f;->f:Ljava/lang/String;

    iput-object p3, p0, Lj6/f;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lj6/f;->e:Lj6/i;

    iget-object v1, p0, Lj6/f;->f:Ljava/lang/String;

    iget-object v2, p0, Lj6/f;->g:Ljava/lang/Object;

    invoke-static {v0, v1, v2}, Lj6/i;->g(Lj6/i;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method
