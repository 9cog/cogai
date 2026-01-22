.class final Lb3/f0;
.super Lb3/g0;
.source "SourceFile"


# instance fields
.field final synthetic e:Landroid/content/Intent;

.field final synthetic f:La3/f;


# direct methods
.method constructor <init>(Landroid/content/Intent;La3/f;I)V
    .locals 0

    iput-object p1, p0, Lb3/f0;->e:Landroid/content/Intent;

    iput-object p2, p0, Lb3/f0;->f:La3/f;

    invoke-direct {p0}, Lb3/g0;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-object v0, p0, Lb3/f0;->e:Landroid/content/Intent;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lb3/f0;->f:La3/f;

    const/4 v2, 0x2

    invoke-interface {v1, v0, v2}, La3/f;->startActivityForResult(Landroid/content/Intent;I)V

    :cond_0
    return-void
.end method
