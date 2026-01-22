.class public final synthetic Lz/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw0/a;


# instance fields
.field public final synthetic a:Lz/o;


# direct methods
.method public synthetic constructor <init>(Lz/o;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz/k;->a:Lz/o;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lz/k;->a:Lz/o;

    check-cast p1, Lz/f0;

    invoke-virtual {v0, p1}, Lz/o;->i(Lz/f0;)V

    return-void
.end method
