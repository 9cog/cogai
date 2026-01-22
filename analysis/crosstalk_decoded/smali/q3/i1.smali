.class final Lq3/i1;
.super Lq3/y;
.source "SourceFile"


# instance fields
.field private final g:Lq3/k1;


# direct methods
.method constructor <init>(Lq3/k1;I)V
    .locals 1

    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    move-result v0

    invoke-direct {p0, v0, p2}, Lq3/y;-><init>(II)V

    iput-object p1, p0, Lq3/i1;->g:Lq3/k1;

    return-void
.end method


# virtual methods
.method protected final b(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lq3/i1;->g:Lq3/k1;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
