package com.pseudoelephant.arcanerelay.core.adapters;

import java.util.function.Consumer;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import com.hypixel.hytale.component.AddReason;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Holder;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;

public final class ChunkStoreCommandBufferAdapter
        extends AbstractComponentAccessorAdapter<ChunkStore>
        implements ChunkStoreCommandBufferLike {

    public ChunkStoreCommandBufferAdapter(@Nonnull CommandBuffer<ChunkStore> buffer) {
        super(buffer);
    }

    @Override
    public void run(@Nonnull Consumer<Store<ChunkStore>> consumer) {
        ((CommandBuffer<ChunkStore>) delegate).run(consumer);
    }

    @Override
    @Nullable
    public Ref<ChunkStore> addEntity(@Nonnull Holder<ChunkStore> holder, @Nonnull AddReason reason,
            @Nullable Ref<ChunkStore> parent) {
        return delegate.addEntity(holder, reason, parent);
    }

    @Override
    @Nullable
    public Ref<ChunkStore> getParent(@Nonnull Ref<ChunkStore> ref) {
        return delegate.getParent(ref);
    }
}