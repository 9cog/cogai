.class public final synthetic Lj6/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lj6/i;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Lj6/i;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj6/d;->e:Lj6/i;

    iput p2, p0, Lj6/d;->f:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lj6/d;->e:Lj6/i;

    iget v1, p0, Lj6/d;->f:I

    invoke-static {v0, v1}, Lj6/i;->a(Lj6/i;I)V

    return-void
.end method
